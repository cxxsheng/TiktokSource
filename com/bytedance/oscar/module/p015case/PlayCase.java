package com.bytedance.oscar.module.p015case;

import X.AbstractC858420XfB;
import X.C858370Xf6;
import X.C858410XfA;
import X.C858430XfC;
import X.C858440XfD;
import X.C858450XfE;
import X.InterfaceC857810XeC;
import android.os.SystemClock;
import android.view.KeyEvent;
import android.view.MotionEvent;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.JSONArrayProtectorUtils;
import com.bytedance.mt.protector.impl.JSONObjectProtectorUtils;
import com.bytedance.oscar.filecache.extension.FileExtensionKt;
import com.bytedance.oscar.logger.LLog;
import com.bytedance.oscar.module.action.ImeAction;
import com.bytedance.oscar.module.p015case.TargetViewInfo;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.heytap.mcssdk.constant.MessageConstant;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.io.File;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.io.FilesKt__FileReadWriteKt;
import kotlin.jvm.internal.ALambdaS61S1000000_10;
import kotlin.jvm.internal.Intrinsics;
import kotlin.sequences.SequencesKt___SequencesKt;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes14.dex */
public final class PlayCase {
    public static final Companion LJI = new Companion();
    public final long LIZ;
    public final int LIZIZ;
    public final int LIZJ;
    public final List<? extends AbstractC858420XfB> LIZLLL;
    public final Map<String, String> LJ;
    public final float LJFF;

    public static final class Companion {
        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r8v0, types: [X.0Xf2] */
        /* JADX WARN: Type inference failed for: r8v1, types: [X.0Xf6] */
        /* JADX WARN: Type inference failed for: r8v17, types: [X.0XfA] */
        /* JADX WARN: Type inference failed for: r8v2, types: [com.bytedance.oscar.module.action.ImeAction] */
        /* JADX WARN: Type inference failed for: r8v3, types: [X.0Xf3] */
        /* JADX WARN: Type inference failed for: r8v5, types: [X.0Xf8] */
        /* JADX WARN: Type inference failed for: r8v6, types: [java.lang.Object] */
        public static PlayCase LIZ(JSONObject jSONObject) throws JSONException {
            ArrayList arrayList;
            LinkedHashMap linkedHashMap;
            ?? c858370Xf6;
            String strOptString;
            int i;
            TargetViewInfo targetViewInfo;
            int length;
            int i2;
            MotionEvent motionEventObtain;
            int length2;
            int i3;
            String text;
            String description;
            String os = JSONObjectProtectorUtils.getString(jSONObject, "os");
            String caseName = JSONObjectProtectorUtils.getString(jSONObject, "case_name");
            long j = JSONObjectProtectorUtils.getLong(jSONObject, "date");
            JSONArray jSONArray = new JSONArray(jSONObject.optString("actions"));
            if (jSONArray.length() != 0) {
                arrayList = new ArrayList();
                int length3 = jSONArray.length();
                for (int i4 = 0; i4 < length3; i4++) {
                    JSONObject jSONObject2 = (JSONObject) jSONArray.get(i4);
                    if (jSONObject2.has("event")) {
                        C858410XfA.k.getClass();
                        String process = JSONObjectProtectorUtils.getString(jSONObject2, "process");
                        if (jSONObject2.has("target_view")) {
                            C858440XfD c858440XfD = TargetViewInfo.CREATOR;
                            JSONObject jSONObject3 = JSONObjectProtectorUtils.getJSONObject(jSONObject2, "target_view");
                            Intrinsics.checkExpressionValueIsNotNull(jSONObject3, "json.getJSONObject(JSON_TARGET_VIEW)");
                            c858440XfD.getClass();
                            C858430XfC c858430XfC = ViewInfo.CREATOR;
                            JSONObject jSONObject4 = JSONObjectProtectorUtils.getJSONObject(jSONObject3, "target_view");
                            Intrinsics.checkExpressionValueIsNotNull(jSONObject4, "json.getJSONObject(JSON_TARGET_VIEW)");
                            c858430XfC.getClass();
                            ViewInfo viewInfoLIZ = C858430XfC.LIZ(jSONObject4);
                            int i5 = JSONObjectProtectorUtils.getInt(jSONObject3, "location_x");
                            int i6 = JSONObjectProtectorUtils.getInt(jSONObject3, "location_y");
                            String viewId = jSONObject3.optString("view_id", "");
                            String node = jSONObject3.optString("node", "");
                            int iOptInt = jSONObject3.optInt("window_attribute", -1);
                            int iOptInt2 = jSONObject3.optInt("page_type", -1);
                            int iOptInt3 = jSONObject3.optInt("index", -1);
                            if (!jSONObject3.has("text")) {
                                text = "";
                            } else {
                                text = JSONObjectProtectorUtils.getString(jSONObject3, "text");
                            }
                            if (!jSONObject3.has(MiPushMessage.KEY_DESC)) {
                                description = "";
                            } else {
                                description = JSONObjectProtectorUtils.getString(jSONObject3, MiPushMessage.KEY_DESC);
                            }
                            int iOptInt4 = jSONObject3.optInt("windowoffset_x");
                            int iOptInt5 = jSONObject3.optInt("windowoffset_y");
                            Intrinsics.checkExpressionValueIsNotNull(viewId, "viewId");
                            Intrinsics.checkExpressionValueIsNotNull(node, "node");
                            Intrinsics.checkExpressionValueIsNotNull(text, "text");
                            Intrinsics.checkExpressionValueIsNotNull(description, "description");
                            targetViewInfo = new TargetViewInfo(viewInfoLIZ, i5, i6, iOptInt4, iOptInt5, viewId, node, iOptInt, iOptInt2, text, description, "", iOptInt3);
                        } else {
                            TargetViewInfo.CREATOR.getClass();
                            targetViewInfo = TargetViewInfo.n;
                        }
                        JSONObject jSONObject5 = JSONObjectProtectorUtils.getJSONObject(jSONObject2, "event");
                        Intrinsics.checkExpressionValueIsNotNull(jSONObject5, "json.getJSONObject(JSON_EVENT)");
                        if (!jSONObject5.has("history")) {
                            long j2 = JSONObjectProtectorUtils.getLong(jSONObject5, "down_time");
                            long j3 = JSONObjectProtectorUtils.getLong(jSONObject5, "event_time");
                            int i7 = JSONObjectProtectorUtils.getInt(jSONObject5, "action");
                            int i8 = JSONObjectProtectorUtils.getInt(jSONObject5, "meta_state");
                            JSONArray jSONArrayOptJSONArray = jSONObject5.optJSONArray("pointers");
                            if (jSONArrayOptJSONArray != null) {
                                length2 = jSONArrayOptJSONArray.length();
                            } else {
                                length2 = 0;
                            }
                            int i9 = length2 + 1;
                            C858450XfE.LIZ(i9);
                            MotionEvent.PointerCoords[] pointerCoordsArr = C858410XfA.i;
                            if (pointerCoordsArr == null) {
                                Intrinsics.throwNpe();
                            }
                            MotionEvent.PointerProperties[] pointerPropertiesArr = C858410XfA.j;
                            if (pointerPropertiesArr == null) {
                                Intrinsics.throwNpe();
                            }
                            MotionEvent.PointerProperties pointerProperties = pointerPropertiesArr[0];
                            if (jSONArrayOptJSONArray != null) {
                                i3 = JSONObjectProtectorUtils.getInt(jSONObject5, "pointer_id");
                            } else {
                                i3 = 0;
                            }
                            pointerProperties.id = i3;
                            pointerCoordsArr[0].x = (float) JSONObjectProtectorUtils.getDouble(jSONObject5, "x");
                            pointerCoordsArr[0].y = (float) JSONObjectProtectorUtils.getDouble(jSONObject5, "y");
                            pointerCoordsArr[0].pressure = (float) jSONObject5.optDouble("pressure", 1.0d);
                            if (jSONArrayOptJSONArray != null) {
                                int length4 = jSONArrayOptJSONArray.length();
                                int i10 = 0;
                                while (i10 < length4) {
                                    JSONObject jSONObject6 = (JSONObject) jSONArrayOptJSONArray.get(i10);
                                    i10++;
                                    pointerPropertiesArr[i10].id = JSONObjectProtectorUtils.getInt(jSONObject6, "pointer_id");
                                    pointerCoordsArr[i10].x = (float) JSONObjectProtectorUtils.getDouble(jSONObject6, "x");
                                    pointerCoordsArr[i10].y = (float) JSONObjectProtectorUtils.getDouble(jSONObject6, "y");
                                    pointerCoordsArr[i10].pressure = (float) jSONObject6.optDouble("pressure", 1.0d);
                                }
                            }
                            motionEventObtain = MotionEvent.obtain(j2, j3, i7, i9, pointerPropertiesArr, pointerCoordsArr, i8, 0, 1.0f, 1.0f, 0, 0, MessageConstant.MessageType.MESSAGE_APP, 0);
                            Intrinsics.checkExpressionValueIsNotNull(motionEventObtain, "obtain(\n                …          0\n            )");
                        } else {
                            long j4 = JSONObjectProtectorUtils.getLong(jSONObject5, "down_time");
                            int i11 = JSONObjectProtectorUtils.getInt(jSONObject5, "action");
                            int i12 = JSONObjectProtectorUtils.getInt(jSONObject5, "meta_state");
                            JSONArray jSONArrayOptJSONArray2 = jSONObject5.optJSONArray("pointers");
                            if (jSONArrayOptJSONArray2 != null) {
                                length = jSONArrayOptJSONArray2.length();
                            } else {
                                length = 0;
                            }
                            int i13 = length + 1;
                            C858450XfE.LIZ(i13);
                            MotionEvent.PointerCoords[] pointerCoordsArr2 = C858410XfA.i;
                            if (pointerCoordsArr2 == null) {
                                Intrinsics.throwNpe();
                            }
                            MotionEvent.PointerProperties[] pointerPropertiesArr2 = C858410XfA.j;
                            if (pointerPropertiesArr2 == null) {
                                Intrinsics.throwNpe();
                            }
                            MotionEvent.PointerProperties pointerProperties2 = pointerPropertiesArr2[0];
                            if (jSONArrayOptJSONArray2 != null) {
                                i2 = JSONObjectProtectorUtils.getInt(jSONObject5, "pointer_id");
                            } else {
                                i2 = 0;
                            }
                            pointerProperties2.id = i2;
                            if (jSONArrayOptJSONArray2 != null) {
                                int length5 = jSONArrayOptJSONArray2.length();
                                int i14 = 0;
                                while (i14 < length5) {
                                    JSONObject jSONObject7 = (JSONObject) jSONArrayOptJSONArray2.get(i14);
                                    i14++;
                                    pointerPropertiesArr2[i14].id = JSONObjectProtectorUtils.getInt(jSONObject7, "pointer_id");
                                }
                            }
                            JSONArray jSONArray2 = JSONObjectProtectorUtils.getJSONArray(jSONObject5, "history");
                            int length6 = jSONArray2.length();
                            JSONObject jSONObject8 = JSONArrayProtectorUtils.getJSONObject(jSONArray2, 0);
                            JSONArray jSONArray3 = JSONObjectProtectorUtils.getJSONArray(jSONObject8, "pointers");
                            Intrinsics.checkExpressionValueIsNotNull(jSONArray3, "history0.getJSONArray(JSON_POINTERS)");
                            int length7 = jSONArray3.length();
                            for (int i15 = 0; i15 < length7; i15++) {
                                JSONObject jSONObject9 = (JSONObject) jSONArray3.get(i15);
                                pointerCoordsArr2[i15].x = (float) JSONObjectProtectorUtils.getDouble(jSONObject9, "x");
                                pointerCoordsArr2[i15].y = (float) JSONObjectProtectorUtils.getDouble(jSONObject9, "y");
                                pointerCoordsArr2[i15].pressure = (float) jSONObject9.optDouble("pressure", 1.0d);
                            }
                            motionEventObtain = MotionEvent.obtain(j4, JSONObjectProtectorUtils.getLong(jSONObject8, "event_time"), i11, i13, pointerPropertiesArr2, pointerCoordsArr2, i12, 0, 1.0f, 1.0f, 0, 0, 0, 0);
                            for (int i16 = 1; i16 < length6; i16++) {
                                JSONObject jSONObject10 = JSONArrayProtectorUtils.getJSONObject(jSONArray2, i16);
                                long j5 = JSONObjectProtectorUtils.getLong(jSONObject10, "event_time");
                                JSONArray jSONArray4 = JSONObjectProtectorUtils.getJSONArray(jSONObject10, "pointers");
                                Intrinsics.checkExpressionValueIsNotNull(jSONArray4, "historyX.getJSONArray(JSON_POINTERS)");
                                int length8 = jSONArray4.length();
                                for (int i17 = 0; i17 < length8; i17++) {
                                    JSONObject jSONObject11 = (JSONObject) jSONArray4.get(i17);
                                    pointerCoordsArr2[i17].x = (float) JSONObjectProtectorUtils.getDouble(jSONObject11, "x");
                                    pointerCoordsArr2[i17].y = (float) JSONObjectProtectorUtils.getDouble(jSONObject11, "y");
                                    pointerCoordsArr2[i17].pressure = (float) jSONObject11.optDouble("pressure", 1.0d);
                                }
                                motionEventObtain.addBatch(j5, pointerCoordsArr2, 0);
                            }
                            long j6 = JSONObjectProtectorUtils.getLong(jSONObject5, "event_time");
                            pointerCoordsArr2[0].x = (float) JSONObjectProtectorUtils.getDouble(jSONObject5, "x");
                            pointerCoordsArr2[0].y = (float) JSONObjectProtectorUtils.getDouble(jSONObject5, "y");
                            pointerCoordsArr2[0].pressure = (float) jSONObject5.optDouble("pressure", 1.0d);
                            if (jSONArrayOptJSONArray2 != null) {
                                int length9 = jSONArrayOptJSONArray2.length();
                                int i18 = 0;
                                while (i18 < length9) {
                                    JSONObject jSONObject12 = (JSONObject) jSONArrayOptJSONArray2.get(i18);
                                    i18++;
                                    pointerCoordsArr2[i18].x = (float) JSONObjectProtectorUtils.getDouble(jSONObject12, "x");
                                    pointerCoordsArr2[i18].y = (float) JSONObjectProtectorUtils.getDouble(jSONObject12, "y");
                                    pointerCoordsArr2[i18].pressure = (float) jSONObject12.optDouble("pressure", 1.0d);
                                }
                            }
                            motionEventObtain.addBatch(j6, pointerCoordsArr2, i12);
                        }
                        int i19 = JSONObjectProtectorUtils.getInt(jSONObject2, "index");
                        String string = JSONObjectProtectorUtils.getString(jSONObject2, "activity");
                        int i20 = JSONObjectProtectorUtils.getInt(jSONObject2, "velocity_x");
                        int i21 = JSONObjectProtectorUtils.getInt(jSONObject2, "velocity_y");
                        Intrinsics.checkExpressionValueIsNotNull(process, "process");
                        c858370Xf6 = new C858410XfA(targetViewInfo, motionEventObtain, process, i19, string, i20, i21);
                    } else if (jSONObject2.has("key")) {
                        final String process2 = JSONObjectProtectorUtils.getString(jSONObject2, "process");
                        JSONObject jSONObject13 = JSONObjectProtectorUtils.getJSONObject(jSONObject2, "key");
                        final KeyEvent keyEvent = new KeyEvent(JSONObjectProtectorUtils.getLong(jSONObject13, "down_time"), JSONObjectProtectorUtils.getLong(jSONObject13, "event_time"), JSONObjectProtectorUtils.getInt(jSONObject13, "action"), JSONObjectProtectorUtils.getInt(jSONObject13, "key_code"), JSONObjectProtectorUtils.getInt(jSONObject13, "repeat_count"));
                        final int i22 = JSONObjectProtectorUtils.getInt(jSONObject2, "index");
                        Intrinsics.checkExpressionValueIsNotNull(process2, "process");
                        c858370Xf6 = new AbstractC858420XfB(process2, i22, keyEvent) { // from class: X.0Xf8
                            public static final /* synthetic */ int f = 0;
                            public final KeyEvent e;

                            @Override // X.AbstractC858420XfB
                            public final boolean LJ() {
                                return true;
                            }

                            @Override // X.AbstractC858420XfB
                            public final long LIZ() {
                                return this.e.getEventTime();
                            }

                            @Override // X.AbstractC858420XfB
                            public final JSONObject LJFF() throws JSONException {
                                JSONObject jSONObjectLJFF = super.LJFF();
                                KeyEvent keyEvent2 = this.e;
                                JSONObject jSONObject14 = new JSONObject();
                                jSONObject14.put("down_time", keyEvent2.getDownTime());
                                jSONObject14.put("event_time", keyEvent2.getEventTime());
                                jSONObject14.put("action", keyEvent2.getAction());
                                jSONObject14.put("key_code", keyEvent2.getKeyCode());
                                jSONObject14.put("repeat_count", keyEvent2.getRepeatCount());
                                jSONObjectLJFF.put("key", jSONObject14);
                                return jSONObjectLJFF;
                            }

                            @Override // X.AbstractC858420XfB
                            public final void LIZJ(WindowCallbackC1907240zcd windowCallbackC1907240zcd) {
                                StringBuilder sb = StringBuilderCache.get();
                                sb.append("第{");
                                sb.append(this.c);
                                sb.append("}手势:KeyAction code:");
                                sb.append(this.e.getKeyCode());
                                LLog.LIZIZ("KeyAction", StringBuilderCache.release(sb), new Object[0]);
                                windowCallbackC1907240zcd.a.dispatchKeyEvent(this.e);
                            }

                            {
                                TargetViewInfo.CREATOR.getClass();
                                TargetViewInfo targetViewInfo2 = TargetViewInfo.n;
                                this.e = keyEvent;
                            }
                        };
                    } else if (jSONObject2.has("capture_end")) {
                        final String process3 = JSONObjectProtectorUtils.getString(jSONObject2, "process");
                        final long j7 = JSONObjectProtectorUtils.getLong(jSONObject2, "capture_end");
                        final long jOptLong = jSONObject2.optLong("timestamp", -1L);
                        final int i23 = JSONObjectProtectorUtils.getInt(jSONObject2, "index");
                        Intrinsics.checkExpressionValueIsNotNull(process3, "process");
                        c858370Xf6 = new AbstractC858420XfB(j7, jOptLong, process3, i23) { // from class: X.0Xf3
                            public static final /* synthetic */ int g = 0;
                            public final long e;
                            public final long f;

                            @Override // X.AbstractC858420XfB
                            public final boolean LJ() {
                                return true;
                            }

                            @Override // X.AbstractC858420XfB
                            public final long LIZ() {
                                return this.e;
                            }

                            @Override // X.AbstractC858420XfB
                            public final JSONObject LJFF() throws JSONException {
                                JSONObject jSONObjectLJFF = super.LJFF();
                                jSONObjectLJFF.put("capture_end", this.e);
                                long j8 = this.f;
                                if (j8 != -1) {
                                    jSONObjectLJFF.put("timestamp", j8);
                                }
                                return jSONObjectLJFF;
                            }

                            @Override // X.AbstractC858420XfB
                            public final void LIZJ(WindowCallbackC1907240zcd windowCallbackC1907240zcd) {
                                StringBuilder sb = StringBuilderCache.get();
                                sb.append("第{");
                                sb.append(this.c);
                                sb.append("}手势:CaptureEndAction");
                                LLog.LIZIZ("CaptureEndAction", StringBuilderCache.release(sb), new Object[0]);
                            }

                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(TargetViewInfo.n, process3, i23);
                                TargetViewInfo.CREATOR.getClass();
                                this.e = j7;
                                this.f = jOptLong;
                            }
                        };
                    } else if (jSONObject2.has("ime")) {
                        String process4 = JSONObjectProtectorUtils.getString(jSONObject2, "process");
                        JSONObject jSONObject14 = JSONObjectProtectorUtils.getJSONObject(jSONObject2, "ime");
                        long j8 = JSONObjectProtectorUtils.getLong(jSONObject14, "event_time");
                        String actionType = JSONObjectProtectorUtils.getString(jSONObject14, "action_type");
                        if (Intrinsics.areEqual(actionType, "action")) {
                            i = JSONObjectProtectorUtils.getInt(jSONObject14, "action_id");
                        } else {
                            i = 0;
                        }
                        int i24 = JSONObjectProtectorUtils.getInt(jSONObject2, "index");
                        Intrinsics.checkExpressionValueIsNotNull(actionType, "actionType");
                        Intrinsics.checkExpressionValueIsNotNull(process4, "process");
                        c858370Xf6 = new ImeAction(i, i24, j8, actionType, process4);
                    } else if (jSONObject2.has("text")) {
                        String process5 = JSONObjectProtectorUtils.getString(jSONObject2, "process");
                        JSONObject jSONObject15 = JSONObjectProtectorUtils.getJSONObject(jSONObject2, "text");
                        long j9 = JSONObjectProtectorUtils.getLong(jSONObject15, "event_time");
                        if (jSONObject15.has("origin_text")) {
                            strOptString = jSONObject15.optString("origin_text");
                        } else {
                            strOptString = null;
                        }
                        int i25 = JSONObjectProtectorUtils.getInt(jSONObject2, "index");
                        Intrinsics.checkExpressionValueIsNotNull(process5, "process");
                        c858370Xf6 = new C858370Xf6(j9, process5, i25);
                        c858370Xf6.e = strOptString;
                    } else if (jSONObject2.has("popup")) {
                        final String process6 = JSONObjectProtectorUtils.getString(jSONObject2, "process");
                        final long j10 = JSONObjectProtectorUtils.getLong(JSONObjectProtectorUtils.getJSONObject(jSONObject2, "popup"), "event_time");
                        final int i26 = JSONObjectProtectorUtils.getInt(jSONObject2, "index");
                        Intrinsics.checkExpressionValueIsNotNull(process6, "process");
                        c858370Xf6 = new AbstractC858420XfB(j10, process6, i26) { // from class: X.0Xf2
                            public static final /* synthetic */ int f = 0;
                            public final long e;

                            @Override // X.AbstractC858420XfB
                            public final boolean LJ() {
                                return true;
                            }

                            @Override // X.AbstractC858420XfB
                            public final long LIZ() {
                                return this.e;
                            }

                            @Override // X.AbstractC858420XfB
                            public final JSONObject LJFF() throws JSONException {
                                JSONObject jSONObjectLJFF = super.LJFF();
                                JSONObject jSONObject16 = new JSONObject();
                                jSONObject16.put("event_time", this.e);
                                jSONObjectLJFF.put("popup", jSONObject16);
                                return jSONObjectLJFF;
                            }

                            @Override // X.AbstractC858420XfB
                            public final void LIZJ(WindowCallbackC1907240zcd windowCallbackC1907240zcd) {
                                if (!(windowCallbackC1907240zcd.b instanceof C0WSY)) {
                                    LLog.LIZJ("PopWindowAction", "不符合popupwindow", new Object[0]);
                                    return;
                                }
                                long jUptimeMillis = SystemClock.uptimeMillis();
                                windowCallbackC1907240zcd.a.dispatchKeyEvent(new KeyEvent(jUptimeMillis, jUptimeMillis, 0, 4, 0));
                                windowCallbackC1907240zcd.a.dispatchKeyEvent(new KeyEvent(jUptimeMillis, jUptimeMillis, 1, 4, 0));
                            }

                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(TargetViewInfo.n, process6, i26);
                                TargetViewInfo.CREATOR.getClass();
                                this.e = j10;
                            }
                        };
                    } else {
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("unable to parse from json: ");
                        sb.append(jSONObject2.toString(4));
                        throw new JSONException(StringBuilderCache.release(sb));
                    }
                    arrayList.add(c858370Xf6);
                }
            } else {
                arrayList = null;
            }
            int i27 = JSONObjectProtectorUtils.getInt(jSONObject, "screen_width");
            int i28 = JSONObjectProtectorUtils.getInt(jSONObject, "screen_height");
            JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("extra_data");
            if (jSONObjectOptJSONObject != null) {
                linkedHashMap = new LinkedHashMap();
                Iterator<String> itKeys = jSONObjectOptJSONObject.keys();
                Intrinsics.checkExpressionValueIsNotNull(itKeys, "extraData.keys()");
                while (itKeys.hasNext()) {
                    String key = itKeys.next();
                    String it = jSONObjectOptJSONObject.optString(key);
                    Intrinsics.checkExpressionValueIsNotNull(key, "key");
                    Intrinsics.checkExpressionValueIsNotNull(it, "it");
                    linkedHashMap.put(key, it);
                }
            } else {
                linkedHashMap = null;
            }
            String extraInfo = jSONObject.optString("extra_info", "");
            float f = (float) JSONObjectProtectorUtils.getDouble(jSONObject, "density");
            Intrinsics.checkExpressionValueIsNotNull(os, "os");
            Intrinsics.checkExpressionValueIsNotNull(caseName, "caseName");
            Intrinsics.checkExpressionValueIsNotNull(extraInfo, "extraInfo");
            return new PlayCase(j, i27, i28, arrayList, linkedHashMap, f);
        }

        public static PlayCase LIZIZ(InterfaceC857810XeC interfaceC857810XeC, String str) {
            File file = (File) SequencesKt___SequencesKt.firstOrNull(SequencesKt___SequencesKt.filter(FileExtensionKt.LIZJ(interfaceC857810XeC.toFile(), false), new ALambdaS61S1000000_10(str, 2)));
            PlayCase playCaseLIZ = null;
            if (file != null) {
                try {
                    playCaseLIZ = LIZ(new JSONObject(FilesKt__FileReadWriteKt.readText$default(file, null, 1, null)));
                    return playCaseLIZ;
                } catch (JSONException e) {
                    CatcherTrace.reportThrowable(e, "c.b.os.mod.case.PlayCase$Companion", "lo", "org/json/JSONException", ProfileManager.VERSION);
                    LLog.LJIIIZ.getClass();
                    LLog.LJFF("PlayCase", e, "load failed:", new Object[0]);
                }
            }
            return playCaseLIZ;
        }
    }

    public PlayCase(long j, int i, int i2, List list, Map map, float f) {
        this.LIZ = j;
        this.LIZIZ = i;
        this.LIZJ = i2;
        this.LIZLLL = list;
        this.LJ = map;
        this.LJFF = f;
    }
}
