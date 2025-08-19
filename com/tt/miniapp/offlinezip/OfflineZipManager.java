package com.tt.miniapp.offlinezip;

import android.content.Context;
import android.net.Uri;
import android.text.TextUtils;
import com.bytedance.bdp.appbase.base.ipc.BdpIpcService;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.bdpbase.ipc.IpcBaseCallback;
import com.bytedance.bdp.bdpbase.manager.BdpManager;
import com.bytedance.bdp.bdpbase.util.ProcessUtil;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.JSONObjectProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.tt.miniapp.settings.data.SettingsDAO;
import com.tt.miniapp.settings.keys.Settings;
import com.tt.miniapphost.AppbrandHostConstants;
import java.io.File;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.text.StringsKt__StringsJVMKt;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes30.dex */
public final class OfflineZipManager implements IOfflineZipService {
    public static final OfflineZipManager INSTANCE = new OfflineZipManager();
    public final /* synthetic */ OfflineZipServiceImpl $$delegate_0 = new OfflineZipServiceImpl();

    @Override // com.tt.miniapp.offlinezip.IOfflineZipService
    public String getDEBUG_FLAG() {
        return this.$$delegate_0.getDEBUG_FLAG();
    }

    @Override // com.tt.miniapp.offlinezip.IOfflineZipService
    public String getEXTERNAL_OFFLINE_PATH() {
        return this.$$delegate_0.getEXTERNAL_OFFLINE_PATH();
    }

    @Override // com.tt.miniapp.offlinezip.IOfflineZipService
    public int getInternalOfflineZipVersion(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return this.$$delegate_0.getInternalOfflineZipVersion(context);
    }

    @Override // com.tt.miniapp.offlinezip.IOfflineZipService
    public String getMD5_FILE_SUFFIX() {
        return this.$$delegate_0.getMD5_FILE_SUFFIX();
    }

    @Override // com.tt.miniapp.offlinezip.IOfflineZipService
    public String getSpecifiedOfflineModuleMd5(Context context, String moduleName) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(moduleName, "moduleName");
        return this.$$delegate_0.getSpecifiedOfflineModuleMd5(context, moduleName);
    }

    @Override // com.tt.miniapp.offlinezip.IOfflineZipService
    public String getSpecifiedOfflineModuleVersion(Context context, String moduleName) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(moduleName, "moduleName");
        return this.$$delegate_0.getSpecifiedOfflineModuleVersion(context, moduleName);
    }

    @Override // com.tt.miniapp.offlinezip.IOfflineZipService
    public String getVERSION_FILE_NAME() {
        return this.$$delegate_0.getVERSION_FILE_NAME();
    }

    @Override // com.tt.miniapp.offlinezip.IOfflineZipService
    public String getZIP_FILE_SUFFIX() {
        return this.$$delegate_0.getZIP_FILE_SUFFIX();
    }

    @Override // com.tt.miniapp.offlinezip.IOfflineZipService
    public boolean isOfflineModuleNeedUpdate(Context context, String moduleName, String md5) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(moduleName, "moduleName");
        Intrinsics.checkNotNullParameter(md5, "md5");
        return this.$$delegate_0.isOfflineModuleNeedUpdate(context, moduleName, md5);
    }

    @Override // com.tt.miniapp.offlinezip.IOfflineZipService
    public void setInternalOfflineZipVersion(Context context, int i) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.$$delegate_0.setInternalOfflineZipVersion(context, i);
    }

    @Override // com.tt.miniapp.offlinezip.IOfflineZipService
    public void setSpecifiedOfflineModuleMd5(String path, String md5) {
        Intrinsics.checkNotNullParameter(path, "path");
        Intrinsics.checkNotNullParameter(md5, "md5");
        this.$$delegate_0.setSpecifiedOfflineModuleMd5(path, md5);
    }

    @Override // com.tt.miniapp.offlinezip.IOfflineZipService
    public void setSpecifiedOfflineModuleVersion(String path, String version) {
        Intrinsics.checkNotNullParameter(path, "path");
        Intrinsics.checkNotNullParameter(version, "version");
        this.$$delegate_0.setSpecifiedOfflineModuleVersion(path, version);
    }

    private final JSONObject getOfflineZipSettings(Context context) {
        JSONObject jSONObject = SettingsDAO.getJSONObject(context, Settings.BDP_OFFLINE_ZIP);
        if (jSONObject == null) {
            return new JSONObject();
        }
        return jSONObject;
    }

    public final void init(Context context, String preloadId) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(preloadId, "preloadId");
        OfflineZipUpdateManager.INSTANCE.init(context, preloadId);
    }

    private final void ipcUpdateOfflineZip(List<String> list, final OnOfflineZipCheckUpdateResultListener onOfflineZipCheckUpdateResultListener) {
        ((OfflineZipIpcProvider) ((BdpIpcService) BdpManager.getInst().getService(BdpIpcService.class)).getMainBdpIPC().create(OfflineZipIpcProvider.class)).checkUpdateOfflineZip(list, new IpcBaseCallback<Boolean>() { // from class: com.tt.miniapp.offlinezip.OfflineZipManager.ipcUpdateOfflineZip.1
            @Override // com.bytedance.bdp.bdpbase.ipc.IpcBaseCallback
            public void onResponse(int i, String str, Boolean bool) {
                OnOfflineZipCheckUpdateResultListener onOfflineZipCheckUpdateResultListener2;
                if (i == 100 && bool != null && (onOfflineZipCheckUpdateResultListener2 = onOfflineZipCheckUpdateResultListener) != null) {
                    onOfflineZipCheckUpdateResultListener2.onComplete(bool.booleanValue());
                    return;
                }
                OnOfflineZipCheckUpdateResultListener onOfflineZipCheckUpdateResultListener3 = onOfflineZipCheckUpdateResultListener;
                if (onOfflineZipCheckUpdateResultListener3 == null) {
                    return;
                }
                onOfflineZipCheckUpdateResultListener3.onComplete(false);
            }
        });
    }

    private final boolean needForceUpdate(Context context, String str) {
        JSONObject jSONObjectOptJSONObject = getOfflineZipSettings(context).optJSONObject(str);
        if (jSONObjectOptJSONObject != null) {
            boolean zOptBoolean = jSONObjectOptJSONObject.optBoolean("force_update");
            try {
                String md5 = JSONObjectProtectorUtils.getString(jSONObjectOptJSONObject, "md5");
                if (zOptBoolean) {
                    Intrinsics.checkNotNullExpressionValue(md5, "md5");
                    if (isOfflineModuleNeedUpdate(context, str, md5)) {
                        return true;
                    }
                }
            } catch (JSONException e) {
                CatcherTrace.reportThrowable(e, "c.tt.m.off1.off14", "neefor2u", "org/json/JSONException", ProfileManager.VERSION);
                BdpLogger.e("tma_OfflineZipManager", "needForceUpdate", e);
            }
        }
        return false;
    }

    public final void checkUpdateOfflineZip(Context context, OnOfflineZipCheckUpdateResultListener onOfflineZipCheckUpdateResultListener, String... moduleNames) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(moduleNames, "moduleNames");
        if (ProcessUtil.isMainProcess(context)) {
            checkUpdateOfflineZipInMainProcess(context, ArraysKt___ArraysKt.toMutableList(moduleNames), onOfflineZipCheckUpdateResultListener);
        } else {
            ipcUpdateOfflineZip(ArraysKt___ArraysKt.toMutableList(moduleNames), onOfflineZipCheckUpdateResultListener);
        }
    }

    public final String offlineUrlToFileUrl(Context context, String url, boolean z) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(url, "url");
        Uri uri = Uri.parse(url);
        Intrinsics.checkNotNullExpressionValue(uri, "parse(url)");
        return offlineUrlToFileUrl(context, uri, z);
    }

    private final void checkOfflineModuleNeedUpdate(Context context, JSONObject jSONObject, ArrayList<OfflineZipEntity> arrayList) {
        try {
            String moduleName = JSONObjectProtectorUtils.getString(jSONObject, AppbrandHostConstants.Schema_RESERVED_FIELD.PATH);
            String string = JSONObjectProtectorUtils.getString(jSONObject, "url");
            String md5 = JSONObjectProtectorUtils.getString(jSONObject, "md5");
            String strOptString = jSONObject.optString("version");
            boolean zOptBoolean = jSONObject.optBoolean("force_update");
            Intrinsics.checkNotNullExpressionValue(moduleName, "moduleName");
            Intrinsics.checkNotNullExpressionValue(md5, "md5");
            if (isOfflineModuleNeedUpdate(context, moduleName, md5)) {
                arrayList.add(new OfflineZipEntity(moduleName, md5, string, strOptString, zOptBoolean));
            }
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.tt.m.off1.off14", "choffmod2neeu", "org/json/JSONException", ProfileManager.VERSION);
            BdpLogger.e("tma_OfflineZipManager", "checkOfflineModuleNeedUpdate", e);
        }
    }

    public final String offlineUrlToFileUrl(Context context, Uri uri, boolean z) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(uri, "uri");
        if (Intrinsics.areEqual("ttoffline", uri.getScheme())) {
            String string = uri.toString();
            Intrinsics.checkNotNullExpressionValue(string, "uri.toString()");
            String strReplace$default = StringsKt__StringsJVMKt.replace$default(string, "ttoffline:/", "", false, 4, (Object) null);
            if (z && StringsKt__StringsJVMKt.startsWith$default(strReplace$default, "/pay/", false, 2, null)) {
                strReplace$default = StringsKt__StringsJVMKt.replace$default(strReplace$default, "/pay/", "/pay-sandbox/", false, 4, (Object) null);
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append(Uri.fromFile(new File(OfflineZipFileHelper.INSTANCE.getOfflineDir(context).getCanonicalPath())).toString());
            sb.append(strReplace$default);
            return StringBuilderCache.release(sb);
        }
        return "";
    }

    public final void checkUpdateOfflineZipInMainProcess(Context context, List<String> moduleNames, final OnOfflineZipCheckUpdateResultListener onOfflineZipCheckUpdateResultListener) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(moduleNames, "moduleNames");
        JSONObject offlineZipSettings = getOfflineZipSettings(context);
        if (moduleNames.isEmpty()) {
            Iterator<String> itKeys = offlineZipSettings.keys();
            Intrinsics.checkNotNullExpressionValue(itKeys, "offlineZipSettings.keys()");
            while (itKeys.hasNext()) {
                String it = itKeys.next();
                Intrinsics.checkNotNullExpressionValue(it, "it");
                moduleNames.add(it);
            }
            moduleNames.remove("pay-sandbox");
        }
        final ArrayList<OfflineZipEntity> arrayList = new ArrayList<>();
        for (String str : moduleNames) {
            if (offlineZipSettings.has(str)) {
                JSONObject specifiedModuleSettings = offlineZipSettings.optJSONObject(str);
                OfflineZipManager offlineZipManager = INSTANCE;
                Intrinsics.checkNotNullExpressionValue(specifiedModuleSettings, "specifiedModuleSettings");
                offlineZipManager.checkOfflineModuleNeedUpdate(context, specifiedModuleSettings, arrayList);
            } else {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("checkUpdateOfflineZip, offlineZip settings does not have module: ");
                sb.append(str);
                BdpLogger.e("tma_OfflineZipManager", StringBuilderCache.release(sb));
            }
        }
        if (arrayList.isEmpty()) {
            if (onOfflineZipCheckUpdateResultListener != null) {
                onOfflineZipCheckUpdateResultListener.onComplete(true);
            }
        } else {
            final Ref.IntRef intRef = new Ref.IntRef();
            final Ref.BooleanRef booleanRef = new Ref.BooleanRef();
            booleanRef.element = true;
            OfflineZipUpdateManager.INSTANCE.updateModule(context, arrayList, new OnOfflineZipUpdateResultListener() { // from class: com.tt.miniapp.offlinezip.OfflineZipManager.checkUpdateOfflineZipInMainProcess.3
                @Override // com.tt.miniapp.offlinezip.OnOfflineZipUpdateResultListener
                public void onFailed(String moduleName) {
                    OnOfflineZipCheckUpdateResultListener onOfflineZipCheckUpdateResultListener2;
                    Intrinsics.checkNotNullParameter(moduleName, "moduleName");
                    booleanRef.element = false;
                    Ref.IntRef intRef2 = intRef;
                    int i = intRef2.element + 1;
                    intRef2.element = i;
                    if (i == arrayList.size() && (onOfflineZipCheckUpdateResultListener2 = onOfflineZipCheckUpdateResultListener) != null) {
                        onOfflineZipCheckUpdateResultListener2.onComplete(booleanRef.element);
                    }
                }

                @Override // com.tt.miniapp.offlinezip.OnOfflineZipUpdateResultListener
                public void onSuccess(String moduleName) {
                    OnOfflineZipCheckUpdateResultListener onOfflineZipCheckUpdateResultListener2;
                    Intrinsics.checkNotNullParameter(moduleName, "moduleName");
                    Ref.IntRef intRef2 = intRef;
                    int i = intRef2.element + 1;
                    intRef2.element = i;
                    if (i == arrayList.size() && (onOfflineZipCheckUpdateResultListener2 = onOfflineZipCheckUpdateResultListener) != null) {
                        onOfflineZipCheckUpdateResultListener2.onComplete(booleanRef.element);
                    }
                }
            });
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v3, types: [T, java.lang.CharSequence, java.lang.String] */
    public final void loadOfflineResource(final Context context, final String moduleName, final String from, final OnOfflineResourceCheckAvailableListener onOfflineResourceCheckAvailableListener) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(moduleName, "moduleName");
        Intrinsics.checkNotNullParameter(from, "from");
        final Ref.ObjectRef objectRef = new Ref.ObjectRef();
        ?? specifiedOfflineModuleMd5 = getSpecifiedOfflineModuleMd5(context, moduleName);
        objectRef.element = specifiedOfflineModuleMd5;
        if (!TextUtils.isEmpty(specifiedOfflineModuleMd5) && !needForceUpdate(context, moduleName)) {
            OfflineZipEventHelper.mpOfflineZipUse(moduleName, "success", 1, (String) objectRef.element, getSpecifiedOfflineModuleVersion(context, moduleName), from);
            if (onOfflineResourceCheckAvailableListener != null) {
                onOfflineResourceCheckAvailableListener.onComplete(true);
                return;
            }
            return;
        }
        checkUpdateOfflineZip(context, new OnOfflineZipCheckUpdateResultListener() { // from class: com.tt.miniapp.offlinezip.OfflineZipManager.loadOfflineResource.1
            /* JADX WARN: Type inference failed for: r0v1, types: [T, java.lang.String] */
            @Override // com.tt.miniapp.offlinezip.OnOfflineZipCheckUpdateResultListener
            public void onComplete(boolean z) {
                Ref.ObjectRef<String> objectRef2 = objectRef;
                OfflineZipManager offlineZipManager = OfflineZipManager.INSTANCE;
                objectRef2.element = offlineZipManager.getSpecifiedOfflineModuleMd5(context, moduleName);
                if (!TextUtils.isEmpty(objectRef.element)) {
                    String str = moduleName;
                    OfflineZipEventHelper.mpOfflineZipUse(str, "success", 0, objectRef.element, offlineZipManager.getSpecifiedOfflineModuleVersion(context, str), from);
                    OnOfflineResourceCheckAvailableListener onOfflineResourceCheckAvailableListener2 = onOfflineResourceCheckAvailableListener;
                    if (onOfflineResourceCheckAvailableListener2 != null) {
                        onOfflineResourceCheckAvailableListener2.onComplete(true);
                        return;
                    }
                    return;
                }
                String str2 = moduleName;
                OfflineZipEventHelper.mpOfflineZipUse(str2, "fail", 0, objectRef.element, offlineZipManager.getSpecifiedOfflineModuleVersion(context, str2), from);
                OnOfflineResourceCheckAvailableListener onOfflineResourceCheckAvailableListener3 = onOfflineResourceCheckAvailableListener;
                if (onOfflineResourceCheckAvailableListener3 == null) {
                    return;
                }
                onOfflineResourceCheckAvailableListener3.onComplete(false);
            }
        }, moduleName);
    }
}
