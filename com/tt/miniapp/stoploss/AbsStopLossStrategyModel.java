package com.tt.miniapp.stoploss;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.setting.UserPublishActiveness;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;
import org.json.JSONObject;

/* loaded from: classes37.dex */
public abstract class AbsStopLossStrategyModel {
    public static final Companion Companion = new Companion();

    /* loaded from: classes4.dex */
    public static final class Companion {

        public static final class DefaultStopLossStrategyModel extends AbsStopLossStrategyModel {
        }
    }

    public static final class SceneConfig {
        public final int op;
        public final List<String> value;

        private Object[] getObjects() {
            return new Object[]{this.value, Integer.valueOf(this.op)};
        }

        public final SceneConfig copy(List<String> value, int i) {
            Intrinsics.checkNotNullParameter(value, "value");
            return new SceneConfig(value, i);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj instanceof SceneConfig) {
                return CheckNpe.checkEqual(((SceneConfig) obj).getObjects(), getObjects());
            }
            return false;
        }

        public int hashCode() {
            return Objects.hash(getObjects());
        }

        public String toString() {
            return CheckNpe.toStringFormat("AbsStopLossStrategyModel$SceneConfig:%s,%s", getObjects());
        }

        public final int getOp() {
            return this.op;
        }

        public final List<String> getValue() {
            return this.value;
        }

        public SceneConfig(List<String> value, int i) {
            Intrinsics.checkNotNullParameter(value, "value");
            this.value = value;
            this.op = i;
        }
    }

    public static final class SceneModel {
        public static final Companion Companion = new Companion();
        public final SceneConfig entranceForm;
        public final SceneConfig launchFrom;

        public final SceneConfig getEntranceForm() {
            return this.entranceForm;
        }

        public final SceneConfig getLaunchFrom() {
            return this.launchFrom;
        }

        public String toString() {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("SceneModel(entranceForm=");
            sb.append(this.entranceForm);
            sb.append(", launchFrom=");
            sb.append(this.launchFrom);
            sb.append(')');
            return StringBuilderCache.release(sb);
        }

        public static final class Companion {
            public final SceneModel create(JSONObject jsonObject) {
                Integer numValueOf;
                int iIntValue;
                Intrinsics.checkNotNullParameter(jsonObject, "jsonObject");
                JSONObject jSONObjectOptJSONObject = jsonObject.optJSONObject("entranceForm");
                if (jSONObjectOptJSONObject != null) {
                    Integer numValueOf2 = Integer.valueOf(jSONObjectOptJSONObject.optInt("op"));
                    int iIntValue2 = numValueOf2.intValue();
                    if (iIntValue2 >= 0 && iIntValue2 < 2) {
                        int iIntValue3 = numValueOf2.intValue();
                        JSONArray jSONArrayOptJSONArray = jSONObjectOptJSONObject.optJSONArray("value");
                        if (jSONArrayOptJSONArray != null) {
                            ArrayList arrayList = new ArrayList();
                            int length = jSONArrayOptJSONArray.length();
                            for (int i = 0; i < length; i++) {
                                arrayList.add(jSONArrayOptJSONArray.optString(i));
                            }
                            SceneConfig sceneConfig = new SceneConfig(arrayList, iIntValue3);
                            JSONObject jSONObjectOptJSONObject2 = jsonObject.optJSONObject("launchFrom");
                            if (jSONObjectOptJSONObject2 != null && (iIntValue = (numValueOf = Integer.valueOf(jSONObjectOptJSONObject2.optInt("op"))).intValue()) >= 0 && iIntValue < 2) {
                                int iIntValue4 = numValueOf.intValue();
                                JSONArray jSONArrayOptJSONArray2 = jSONObjectOptJSONObject2.optJSONArray("value");
                                if (jSONArrayOptJSONArray2 != null) {
                                    ArrayList arrayList2 = new ArrayList();
                                    int length2 = jSONArrayOptJSONArray2.length();
                                    for (int i2 = 0; i2 < length2; i2++) {
                                        arrayList2.add(jSONArrayOptJSONArray2.optString(i2));
                                    }
                                    return new SceneModel(sceneConfig, new SceneConfig(arrayList2, iIntValue4));
                                }
                            }
                        }
                    }
                }
                return null;
            }
        }

        public SceneModel(SceneConfig sceneConfig, SceneConfig sceneConfig2) {
            this.entranceForm = sceneConfig;
            this.launchFrom = sceneConfig2;
        }
    }

    public final int computeBucket(String issueId, String deviceId) {
        Intrinsics.checkNotNullParameter(issueId, "issueId");
        Intrinsics.checkNotNullParameter(deviceId, "deviceId");
        StringBuilder sb = StringBuilderCache.get();
        sb.append(issueId);
        sb.append('_');
        sb.append(deviceId);
        int i = 0;
        for (int iHashCode = StringBuilderCache.release(sb).hashCode() & UserPublishActiveness.INVALID_VALUE; iHashCode != 0; iHashCode /= 10) {
            i += iHashCode % 10;
        }
        return i % 100;
    }

    /* JADX WARN: Removed duplicated region for block: B:32:0x005a A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:37:0x001b A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean matchScene(java.lang.String r7, java.lang.String r8, boolean r9, boolean r10, java.util.List<com.tt.miniapp.stoploss.AbsStopLossStrategyModel.SceneModel> r11) {
        /*
            r6 = this;
            java.lang.String r0 = "launchFrom"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r7, r0)
            java.lang.String r0 = "entranceForm"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r8, r0)
            java.lang.String r0 = "sceneList"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r11, r0)
            r3 = 1
            if (r9 == 0) goto L13
            return r3
        L13:
            r5 = 0
            if (r10 != 0) goto L17
            return r5
        L17:
            java.util.Iterator r2 = r11.iterator()
        L1b:
            boolean r0 = r2.hasNext()
            if (r0 == 0) goto L92
            java.lang.Object r4 = r2.next()
            com.tt.miniapp.stoploss.AbsStopLossStrategyModel$SceneModel r4 = (com.tt.miniapp.stoploss.AbsStopLossStrategyModel.SceneModel) r4
            com.tt.miniapp.stoploss.AbsStopLossStrategyModel$SceneConfig r0 = r4.getEntranceForm()
            int r0 = r0.getOp()
            if (r0 != 0) goto L85
            com.tt.miniapp.stoploss.AbsStopLossStrategyModel$SceneConfig r0 = r4.getEntranceForm()
            java.util.List r0 = r0.getValue()
            boolean r0 = r0.contains(r8)
            if (r0 != 0) goto L83
            r1 = 1
        L40:
            com.tt.miniapp.stoploss.AbsStopLossStrategyModel$SceneConfig r0 = r4.getLaunchFrom()
            int r0 = r0.getOp()
            if (r0 != 0) goto L74
            com.tt.miniapp.stoploss.AbsStopLossStrategyModel$SceneConfig r0 = r4.getLaunchFrom()
            java.util.List r0 = r0.getValue()
            boolean r0 = r0.contains(r7)
            if (r0 != 0) goto L1b
        L58:
            if (r1 == 0) goto L1b
            java.lang.Object[] r2 = new java.lang.Object[r3]
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "matchScene: "
            r1.append(r0)
            r1.append(r4)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            r2[r5] = r0
            java.lang.String r0 = "StopLossService"
            com.bytedance.bdp.appbase.base.log.BdpLogger.d(r0, r2)
            return r3
        L74:
            com.tt.miniapp.stoploss.AbsStopLossStrategyModel$SceneConfig r0 = r4.getLaunchFrom()
            java.util.List r0 = r0.getValue()
            boolean r0 = r0.contains(r7)
            if (r0 == 0) goto L1b
            goto L58
        L83:
            r1 = 0
            goto L40
        L85:
            com.tt.miniapp.stoploss.AbsStopLossStrategyModel$SceneConfig r0 = r4.getEntranceForm()
            java.util.List r0 = r0.getValue()
            boolean r1 = r0.contains(r8)
            goto L40
        L92:
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tt.miniapp.stoploss.AbsStopLossStrategyModel.matchScene(java.lang.String, java.lang.String, boolean, boolean, java.util.List):boolean");
    }
}
