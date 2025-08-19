package com.lynx.tasm;

import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import com.lynx.tasm.base.LLog;
import com.lynx.tasm.base.TraceEvent;
import com.lynx.tasm.common.LepusBuffer;
import com.lynx.tasm.common.NullableConcurrentHashMap;
import com.lynx.tasm.core.LynxThreadPool;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONArray;
import org.json.JSONObject;

/* loaded from: classes26.dex */
public final class TemplateData {
    public volatile Map<String, Object> mData;
    public volatile boolean mIsConcurrent;
    public volatile long mJsNativeData;
    public volatile long mNativeData;
    public String mProcessorName;
    public boolean readOnly;
    public final AtomicBoolean mConsumed = new AtomicBoolean(false);
    public List<UpdateAction> mUpdateActions = new ArrayList();

    public enum ActionType {
        STRING_DATA,
        BYTE_BUFFER,
        NATIVE_DATA
    }

    public static native long nativeClone(long j);

    public static native long nativeCreateObject();

    public static native long nativeCreateTemplateData(long j, boolean z, String str, Object obj);

    public static native Object nativeGetData(long j);

    public static native void nativeMergeTemplateData(long j, long j2);

    public static native long nativeParseData(ByteBuffer byteBuffer, int i);

    public static native long nativeParseStringData(String str);

    public static native void nativeReleaseData(long j);

    public static native void nativeReleaseTemplateData(long j);

    public static native long nativeShallowCopy(long j);

    public static native void nativeUpdateData(long j, ByteBuffer byteBuffer, int i);

    public void markConcurrent() {
        this.mIsConcurrent = true;
    }

    public void markReadOnly() {
        this.readOnly = true;
    }

    public static class UpdateAction {
        public ByteBuffer mBuffer;
        public String mJsonString;
        public long mNativeData;
        public final ActionType mType;

        public ByteBuffer getByteBuffer() {
            return this.mBuffer;
        }

        public String getJsonString() {
            return this.mJsonString;
        }

        public long getNativeData() {
            return this.mNativeData;
        }

        public ActionType getType() {
            return this.mType;
        }

        public void finalize() throws Throwable {
            super.finalize();
            long j = this.mNativeData;
            if (j != 0) {
                TemplateData.nativeReleaseData(j);
            }
        }

        public UpdateAction(long j) {
            this.mType = ActionType.NATIVE_DATA;
            this.mNativeData = j;
        }

        public UpdateAction(String str) {
            this.mType = ActionType.STRING_DATA;
            this.mJsonString = str;
        }

        public UpdateAction(ByteBuffer byteBuffer) {
            this.mType = ActionType.BYTE_BUFFER;
            this.mBuffer = byteBuffer;
        }
    }

    public long getNativePtr() {
        return this.mNativeData;
    }

    public boolean isReadOnly() {
        return this.readOnly;
    }

    public String processorName() {
        return this.mProcessorName;
    }

    public static TemplateData empty() {
        return new TemplateData();
    }

    public long getDataForJSThread() {
        return getDataForJSThreadInner();
    }

    public void markConsumed() {
        this.mConsumed.set(true);
    }

    public static boolean checkIfEnvPrepared() {
        return LynxEnv.inst().isNativeLibraryLoaded();
    }

    private void consumeUpdateActions() {
        LynxThreadPool.getAsyncServiceExecutor().execute(new Runnable() { // from class: com.lynx.tasm.TemplateData.1
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public void run() {
                TemplateData.this.getDataForJSThreadInner();
            }
        });
    }

    public boolean checkIsLegalData() {
        if (this.mNativeData != 0) {
            return true;
        }
        return false;
    }

    public void finalize() throws Throwable {
        recycle();
        recycleJsData();
        super.finalize();
    }

    public boolean isEmpty() {
        if (this.mNativeData == 0) {
            return true;
        }
        return false;
    }

    public TemplateData() {
        LynxEnv.inst();
        this.mProcessorName = null;
    }

    private synchronized void ensureInternalMap() {
        Map<String, Object> map;
        if (this.mData == null) {
            if (this.mIsConcurrent) {
                map = new NullableConcurrentHashMap<>();
            } else {
                map = new HashMap<>();
            }
            this.mData = map;
        }
    }

    private synchronized List<UpdateAction> obtainUpdateActions() {
        ArrayList arrayList;
        arrayList = new ArrayList(this.mUpdateActions);
        this.mUpdateActions.clear();
        return arrayList;
    }

    public synchronized void recycle() {
        if (checkIfEnvPrepared() && this.mNativeData != 0) {
            nativeReleaseData(this.mNativeData);
            this.mNativeData = 0L;
        }
    }

    public synchronized void recycleJsData() {
        if (checkIfEnvPrepared() && this.mJsNativeData != 0) {
            nativeReleaseData(this.mJsNativeData);
            this.mJsNativeData = 0L;
        }
    }

    private synchronized List<UpdateAction> getUpdateActionsWithJsNativeData() {
        ArrayList arrayList;
        arrayList = new ArrayList();
        if (this.mJsNativeData != 0) {
            arrayList.add(new UpdateAction(nativeShallowCopy(this.mJsNativeData)));
        }
        arrayList.addAll(this.mUpdateActions);
        consumeUpdateActions();
        return arrayList;
    }

    public TemplateData deepClone() {
        if (!checkIfEnvPrepared()) {
            LLog.e("LynxTemplateData", "deepClone failed since env not ready!");
            return empty();
        }
        flush();
        TemplateData templateDataEmpty = empty();
        if (this.mNativeData != 0) {
            templateDataEmpty.mNativeData = nativeClone(this.mNativeData);
        }
        templateDataEmpty.mProcessorName = this.mProcessorName;
        templateDataEmpty.readOnly = this.readOnly;
        templateDataEmpty.mIsConcurrent = this.mIsConcurrent;
        templateDataEmpty.addUpdateActions(getUpdateActionsWithJsNativeData());
        return templateDataEmpty;
    }

    public Map<Object, Object> toMap() {
        if (!checkIfEnvPrepared()) {
            LLog.w("LynxTemplateData", "toMap failed since env not ready.");
            return null;
        }
        flush();
        if (this.mNativeData == 0) {
            LLog.w("LynxTemplateData", "toMap failed since mNativeData == 0.");
            return null;
        }
        Object objNativeGetData = nativeGetData(this.mNativeData);
        HashMap map = new HashMap();
        if (objNativeGetData instanceof Map) {
            map.putAll((Map) objNativeGetData);
        }
        return map;
    }

    public synchronized void flush() {
        if (!checkIfEnvPrepared()) {
            LLog.w("LynxTemplateData", "Env not ready!");
            return;
        }
        if (this.mData != null && !this.mData.isEmpty()) {
            ByteBuffer byteBufferEncodeMessage = LepusBuffer.INSTANCE.encodeMessage(this.mData);
            this.mData.clear();
            if (byteBufferEncodeMessage != null && byteBufferEncodeMessage.position() > 0) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("flush data.");
                sb.append(this);
                LLog.i("LynxTemplateData", StringBuilderCache.release(sb));
                addUpdateAction(new UpdateAction(byteBufferEncodeMessage));
                if (this.mNativeData == 0) {
                    this.mNativeData = nativeParseData(byteBufferEncodeMessage, byteBufferEncodeMessage.position());
                } else {
                    nativeUpdateData(this.mNativeData, byteBufferEncodeMessage, byteBufferEncodeMessage.position());
                }
            }
            return;
        }
        if (this.mNativeData == 0) {
            this.mNativeData = nativeCreateObject();
        }
    }

    public synchronized long getDataForJSThreadInner() {
        List<UpdateAction> listObtainUpdateActions = obtainUpdateActions();
        if (listObtainUpdateActions.isEmpty()) {
            return this.mJsNativeData;
        }
        if (this.mJsNativeData == 0) {
            this.mJsNativeData = nativeCreateObject();
        }
        for (UpdateAction updateAction : listObtainUpdateActions) {
            if (updateAction.getType() == ActionType.STRING_DATA) {
                String jsonString = updateAction.getJsonString();
                if (!TextUtils.isEmpty(jsonString)) {
                    long jNativeParseStringData = nativeParseStringData(jsonString);
                    nativeMergeTemplateData(this.mJsNativeData, jNativeParseStringData);
                    nativeReleaseData(jNativeParseStringData);
                }
            } else if (updateAction.getType() == ActionType.NATIVE_DATA) {
                nativeMergeTemplateData(this.mJsNativeData, updateAction.getNativeData());
            } else {
                ByteBuffer byteBuffer = updateAction.getByteBuffer();
                if (byteBuffer != null && byteBuffer.position() != 0) {
                    nativeUpdateData(this.mJsNativeData, updateAction.getByteBuffer(), updateAction.getByteBuffer().position());
                }
            }
        }
        return this.mJsNativeData;
    }

    public static void releaseNativeTemplateData(long j) {
        nativeReleaseTemplateData(j);
    }

    public void markState(String str) {
        this.mProcessorName = str;
    }

    public void removeKey(String str) {
        put(str, null);
    }

    public static Object decodeByteBuffer(ByteBuffer byteBuffer) {
        if (byteBuffer != null) {
            return LepusBuffer.INSTANCE.decodeMessage(byteBuffer);
        }
        return null;
    }

    public static TemplateData fromMap(Map<String, Object> map) {
        TraceEvent.beginSection("TemplateData.FromMap");
        TemplateData templateData = new TemplateData(map);
        TraceEvent.endSection("TemplateData.FromMap");
        return templateData;
    }

    public static TemplateData fromString(String str) {
        TraceEvent.beginSection("TemplateData.FromString");
        TemplateData templateData = new TemplateData(str);
        TraceEvent.endSection("TemplateData.FromString");
        return templateData;
    }

    private synchronized void addUpdateAction(UpdateAction updateAction) {
        if (updateAction == null) {
            return;
        }
        if (this.mUpdateActions == null) {
            this.mUpdateActions = new ArrayList();
        }
        this.mUpdateActions.add(updateAction);
    }

    private synchronized void addUpdateActions(List<UpdateAction> list) {
        if (list == null) {
            return;
        }
        if (this.mUpdateActions == null) {
            this.mUpdateActions = new ArrayList();
        }
        this.mUpdateActions.addAll(list);
    }

    public static long createNativeTemplateData(TemplateData templateData) {
        templateData.flush();
        return nativeCreateTemplateData(templateData.getNativePtr(), templateData.isReadOnly(), templateData.processorName(), templateData);
    }

    private void putSafely(Map<String, Object> map) {
        if (map != null && !map.isEmpty()) {
            ensureInternalMap();
            this.mData.putAll(map);
        }
    }

    public void updateData(Map<String, Object> map) {
        if (this.readOnly) {
            LLog.e("Lynx", "can not update readOnly TemplateData");
            return;
        }
        if (this.mConsumed.get()) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("updateData to consumed TemplateData, diff:");
            sb.append(map.keySet());
            LLog.w("Lynx", StringBuilderCache.release(sb));
        }
        putSafely(map);
    }

    public TemplateData(String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        LynxEnv.inst();
        if (!checkIfEnvPrepared()) {
            try {
                putSafely(jsonToMap(new JSONObject(str)));
                return;
            } catch (Throwable th) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
                return;
            }
        }
        this.mNativeData = nativeParseStringData(str);
        this.mProcessorName = null;
        addUpdateAction(new UpdateAction(str));
    }

    public static List<Object> jsonArrayToList(JSONArray jSONArray) {
        ArrayList arrayList = new ArrayList();
        for (int i = 0; i < jSONArray.length(); i++) {
            try {
                Object objJsonArrayToList = jSONArray.get(i);
                if (objJsonArrayToList instanceof JSONObject) {
                    objJsonArrayToList = jsonToMap((JSONObject) objJsonArrayToList);
                } else if (objJsonArrayToList instanceof JSONArray) {
                    objJsonArrayToList = jsonArrayToList((JSONArray) objJsonArrayToList);
                }
                arrayList.add(objJsonArrayToList);
            } catch (Throwable th) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("Failed to parse JSONArray at index ");
                sb.append(i);
                sb.append(": ");
                sb.append(th.getMessage());
                LLog.e("LynxTemplateData", StringBuilderCache.release(sb));
            }
        }
        return arrayList;
    }

    public static Map<String, Object> jsonToMap(JSONObject jSONObject) {
        HashMap map = new HashMap();
        try {
            Iterator<String> itKeys = jSONObject.keys();
            while (itKeys.hasNext()) {
                String next = itKeys.next();
                Object objJsonArrayToList = jSONObject.get(next);
                if (objJsonArrayToList instanceof JSONObject) {
                    objJsonArrayToList = jsonToMap((JSONObject) objJsonArrayToList);
                } else if (objJsonArrayToList instanceof JSONArray) {
                    objJsonArrayToList = jsonArrayToList((JSONArray) objJsonArrayToList);
                }
                map.put(next, objJsonArrayToList);
            }
        } catch (Throwable th) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("Failed to parse JSONObject: ");
            sb.append(th.getMessage());
            LLog.e("LynxTemplateData", StringBuilderCache.release(sb));
        }
        return map;
    }

    public void updateWithTemplateData(TemplateData templateData) {
        if (templateData == null) {
            return;
        }
        if (this == templateData) {
            LLog.w("LynxTemplateData", "can not update TemplateData with self");
            return;
        }
        if (this.readOnly) {
            LLog.w("LynxTemplateData", "can not update readOnly TemplateData");
            return;
        }
        if (!checkIfEnvPrepared()) {
            LLog.w("LynxTemplateData", "updateWithTemplateData failed since env not ready.");
            return;
        }
        if (this.mConsumed.get()) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("updateWithTemplateData to consumed TemplateData, this:");
            sb.append(this);
            sb.append(",diff:");
            sb.append(templateData);
            LLog.w("LynxTemplateData", StringBuilderCache.release(sb));
        }
        flush();
        templateData.flush();
        addUpdateActions(templateData.getUpdateActionsWithJsNativeData());
        if (templateData.getNativePtr() != 0) {
            nativeMergeTemplateData(getNativePtr(), templateData.getNativePtr());
        }
    }

    public TemplateData(Map<String, Object> map) {
        if (map != null && !map.isEmpty()) {
            LynxEnv.inst();
            if (!checkIfEnvPrepared()) {
                putSafely(map);
                return;
            }
            ByteBuffer byteBufferEncodeMessage = LepusBuffer.INSTANCE.encodeMessage(map);
            if (byteBufferEncodeMessage != null && byteBufferEncodeMessage.position() > 0) {
                this.mNativeData = nativeParseData(byteBufferEncodeMessage, byteBufferEncodeMessage.position());
                this.mProcessorName = null;
                addUpdateAction(new UpdateAction(byteBufferEncodeMessage));
            }
        }
    }

    public void updateData(String str, Object obj) {
        put(str, obj);
    }

    private void putSafely(String str, Object obj) {
        ensureInternalMap();
        this.mData.put(str, obj);
    }

    public void put(String str, Object obj) {
        if (this.readOnly) {
            LLog.w("LynxTemplateData", "can not update readOnly TemplateData");
            return;
        }
        if (this.mConsumed.get()) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("put data to consumed TemplateData,key:");
            sb.append(str);
            LLog.w("LynxTemplateData", StringBuilderCache.release(sb));
        }
        putSafely(str, obj);
    }
}
