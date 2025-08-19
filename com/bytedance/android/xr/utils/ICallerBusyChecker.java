package com.bytedance.android.xr.utils;

import X.C1817510xHu;
import X.C1824490xTA;
import X.C1824610xTM;
import X.C1824650xTQ;
import X.C1827570xY8;
import android.app.Activity;
import com.bytedance.android.xr.business.ab.SettingsCallBusyDialogConfig;
import com.bytedance.android.xr.group.room.XrRoomInfo;
import com.bytedance.android.xrsdk.api.model.XrMediaType;
import com.bytedance.im.core.model.Conversation;
import com.im.platform.PlatformAbility;
import java.util.List;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS15S2400000_36;
import kotlin.jvm.internal.ALambdaS26S2300000_36;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes31.dex */
public interface ICallerBusyChecker {
    public static final C1824610xTM LIZ = C1824610xTM.LIZ;

    boolean LIZ(Activity activity, String str, List<String> list, String str2, XrMediaType xrMediaType, Function0<Unit> function0, Function0<Unit> function02);

    void LIZIZ(String str, XrMediaType xrMediaType, String str2, Conversation conversation, XrRoomInfo xrRoomInfo, Pair<String, String>[] pairArr);

    public static final class InFormatLiveRoom implements ICallerBusyChecker {
        @Override // com.bytedance.android.xr.utils.ICallerBusyChecker
        public final void LIZIZ(String str, XrMediaType xrMediaType, String str2, Conversation conversation, XrRoomInfo xrRoomInfo, Pair<String, String>[] pairArr) {
            C1824490xTA.LIZIZ(str, xrMediaType, str2, conversation, xrRoomInfo, pairArr);
        }

        @Override // com.bytedance.android.xr.utils.ICallerBusyChecker
        public final boolean LIZ(Activity context, String str, List<String> uids, String chatType, XrMediaType xrMediaType, Function0<Unit> onContinue, Function0<Unit> onCancel) {
            C1827570xY8 c1827570xY8LIZIZ;
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(uids, "uids");
            Intrinsics.checkNotNullParameter(chatType, "chatType");
            Intrinsics.checkNotNullParameter(onContinue, "onContinue");
            Intrinsics.checkNotNullParameter(onCancel, "onCancel");
            boolean zInFormatLiveRoom = PlatformAbility.LIZIZ.getFormat().inFormatLiveRoom();
            if (zInFormatLiveRoom) {
                C1824650xTQ c1824650xTQLIZ = SettingsCallBusyDialogConfig.LIZ().LIZ();
                if (c1824650xTQLIZ != null) {
                    c1827570xY8LIZIZ = c1824650xTQLIZ.LIZIZ();
                } else {
                    c1827570xY8LIZIZ = null;
                }
                C1817510xHu c1817510xHu = C1817510xHu.LIZ;
                XrtcBusyCheckerKt.LIZ(context, c1827570xY8LIZIZ, C1817510xHu.LIZJ(), new ALambdaS15S2400000_36(this, (InFormatLiveRoom) xrMediaType, (XrMediaType) chatType, str, (String) uids, (List<String>) onContinue, (Function0<Unit>) 0), new ALambdaS15S2400000_36((Function0) onCancel, (Function0<Unit>) this, (InFormatLiveRoom) xrMediaType, (XrMediaType) chatType, str, (String) uids, (List<String>) 1), new ALambdaS26S2300000_36(this, (InFormatLiveRoom) xrMediaType, (XrMediaType) chatType, str, (String) uids, (List<String>) 2));
            }
            return zInFormatLiveRoom;
        }
    }

    public static final class InLivingRoom implements ICallerBusyChecker {
        @Override // com.bytedance.android.xr.utils.ICallerBusyChecker
        public final void LIZIZ(String str, XrMediaType xrMediaType, String str2, Conversation conversation, XrRoomInfo xrRoomInfo, Pair<String, String>[] pairArr) {
            C1824490xTA.LIZIZ(str, xrMediaType, str2, conversation, xrRoomInfo, pairArr);
        }

        @Override // com.bytedance.android.xr.utils.ICallerBusyChecker
        public final boolean LIZ(Activity context, String str, List<String> uids, String chatType, XrMediaType xrMediaType, Function0<Unit> onContinue, Function0<Unit> onCancel) {
            C1827570xY8 c1827570xY8LIZIZ;
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(uids, "uids");
            Intrinsics.checkNotNullParameter(chatType, "chatType");
            Intrinsics.checkNotNullParameter(onContinue, "onContinue");
            Intrinsics.checkNotNullParameter(onCancel, "onCancel");
            PlatformAbility platformAbility = PlatformAbility.LIZIZ;
            if (!platformAbility.getLive().inLivingRoom() && !platformAbility.getLive().floatWindowIsShowing()) {
                return false;
            }
            C1824650xTQ c1824650xTQLIZJ = SettingsCallBusyDialogConfig.LIZ().LIZJ();
            if (c1824650xTQLIZJ != null) {
                c1827570xY8LIZIZ = c1824650xTQLIZJ.LIZIZ();
            } else {
                c1827570xY8LIZIZ = null;
            }
            C1817510xHu c1817510xHu = C1817510xHu.LIZ;
            XrtcBusyCheckerKt.LIZ(context, c1827570xY8LIZIZ, C1817510xHu.LIZJ(), new ALambdaS15S2400000_36(this, (InLivingRoom) xrMediaType, (XrMediaType) chatType, str, (String) uids, (List<String>) onContinue, (Function0<Unit>) 2), new ALambdaS15S2400000_36((Function0) onCancel, (Function0<Unit>) this, (InLivingRoom) xrMediaType, (XrMediaType) chatType, str, (String) uids, (List<String>) 3), new ALambdaS26S2300000_36(this, (InLivingRoom) xrMediaType, (XrMediaType) chatType, str, (String) uids, (List<String>) 3));
            return true;
        }
    }

    public static final class OnVoipCall implements ICallerBusyChecker {
        @Override // com.bytedance.android.xr.utils.ICallerBusyChecker
        public final void LIZIZ(String str, XrMediaType xrMediaType, String str2, Conversation conversation, XrRoomInfo xrRoomInfo, Pair<String, String>[] pairArr) {
            C1824490xTA.LIZIZ(str, xrMediaType, str2, conversation, xrRoomInfo, pairArr);
        }

        /* JADX WARN: Removed duplicated region for block: B:16:0x008a  */
        /* JADX WARN: Type inference failed for: r0v9, types: [T, com.bytedance.im.core.model.Conversation] */
        @Override // com.bytedance.android.xr.utils.ICallerBusyChecker
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final boolean LIZ(android.app.Activity r21, java.lang.String r22, java.util.List<java.lang.String> r23, java.lang.String r24, com.bytedance.android.xrsdk.api.model.XrMediaType r25, kotlin.jvm.functions.Function0<kotlin.Unit> r26, kotlin.jvm.functions.Function0<kotlin.Unit> r27) {
            /*
                r20 = this;
                java.lang.String r0 = "context"
                r2 = r21
                kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r2, r0)
                java.lang.String r0 = "uids"
                r1 = r23
                kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r1, r0)
                java.lang.String r0 = "chatType"
                r6 = r24
                kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r6, r0)
                java.lang.String r0 = "onContinue"
                r8 = r26
                kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r8, r0)
                java.lang.String r0 = "onCancel"
                r13 = r27
                kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r13, r0)
                kotlin.jvm.internal.Ref$ObjectRef r7 = new kotlin.jvm.internal.Ref$ObjectRef
                r7.<init>()
                X.0xHu r0 = X.C1817510xHu.LIZ
                com.bytedance.android.xr.group.room.XrRoomInfo r3 = X.C1817510xHu.LIZJ()
                if (r3 == 0) goto L8a
                r0 = r22
                com.bytedance.im.core.model.Conversation r0 = X.C1824490xTA.LIZ(r0, r1)
                r7.element = r0
                if (r0 == 0) goto L4a
                java.lang.String r1 = r0.getConversationId()
                com.bytedance.android.xr.business.model.XrEvnModel r0 = r3.LJI
                java.lang.String r0 = r0.getConversationId()
                boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
                if (r0 != 0) goto L8a
            L4a:
                r1 = 1
            L4b:
                if (r1 == 0) goto L87
                X.0xTO r0 = com.bytedance.android.xr.business.ab.SettingsCallBusyDialogConfig.LIZ()
                X.0xTQ r0 = r0.LIZLLL()
                if (r0 == 0) goto L88
                X.0xY8 r15 = r0.LIZIZ()
            L5b:
                com.bytedance.android.xr.group.room.XrRoomInfo r16 = X.C1817510xHu.LIZJ()
                kotlin.jvm.internal.ALambdaS44S1400000_36 r3 = new kotlin.jvm.internal.ALambdaS44S1400000_36
                r9 = 2
                r5 = r25
                r4 = r20
                r3.<init>(r4, r5, r6, r7, r8, r9)
                kotlin.jvm.internal.ALambdaS44S1400000_36 r8 = new kotlin.jvm.internal.ALambdaS44S1400000_36
                r14 = 3
                r9 = r4
                r10 = r5
                r11 = r6
                r12 = r7
                r8.<init>(r9, r10, r11, r12, r13, r14)
                kotlin.jvm.internal.ALambdaS101S1300000_36 r9 = new kotlin.jvm.internal.ALambdaS101S1300000_36
                r14 = 1
                r10 = r7
                r11 = r4
                r12 = r5
                r13 = r6
                r9.<init>(r10, r11, r12, r13, r14)
                r14 = r2
                r17 = r3
                r18 = r8
                r19 = r9
                com.bytedance.android.xr.utils.XrtcBusyCheckerKt.LIZ(r14, r15, r16, r17, r18, r19)
            L87:
                return r1
            L88:
                r15 = 0
                goto L5b
            L8a:
                r1 = 0
                goto L4b
            */
            throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.xr.utils.ICallerBusyChecker.OnVoipCall.LIZ(android.app.Activity, java.lang.String, java.util.List, java.lang.String, com.bytedance.android.xrsdk.api.model.XrMediaType, kotlin.jvm.functions.Function0, kotlin.jvm.functions.Function0):boolean");
        }
    }
}
