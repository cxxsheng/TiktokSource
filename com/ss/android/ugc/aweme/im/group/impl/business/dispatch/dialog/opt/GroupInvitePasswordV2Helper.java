package com.ss.android.ugc.aweme.im.group.impl.business.dispatch.dialog.opt;

import O.O;
import X.AbstractC1140420ffp;
import X.C1723450uqC;
import X.C1740710vI2;
import X.C1754270vdu;
import X.C1839010xqa;
import X.C1848800y6N;
import android.app.Activity;
import android.content.ClipData;
import android.content.ClipboardManager;
import android.content.Context;
import android.os.Looper;
import androidx.lifecycle.MutableLiveData;
import com.GlobalProxyLancet;
import com.bytedance.bpea.basics.BPEAException;
import com.bytedance.bpea.cert.token.TokenCert;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.im.core.model.Conversation;
import com.bytedance.im.core.model.Member;
import com.bytedance.im.core.proto.GroupRole;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.timon.clipboard.suite.ab.TMClipboardSuiteAbWrapper;
import com.ss.android.common.util.ToolUtils;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.im.extension.ThreadExtensionKt;
import com.ss.android.ugc.aweme.im.group.api.model.dispatch.PasswordDetail;
import java.util.List;
import java.util.Map;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS212S1100000_36;
import kotlin.jvm.internal.ALambdaS920S0100000_36;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes31.dex */
public final class GroupInvitePasswordV2Helper {
    public final Context LIZ;
    public final C1839010xqa LIZIZ;
    public final List<AbstractC1140420ffp> LIZJ;
    public final MutableLiveData<Unit> LIZLLL;
    public final MutableLiveData<Pair<PwdState, PasswordDetail>> LJ;
    public PasswordDetail LJFF;
    public String LJI;
    public String LJII;
    public Integer LJIIIIZZ;
    public Integer LJIIIZ;

    public final boolean LIZJ() {
        Member member;
        Conversation conversationLJII = C1723450uqC.LIZ().LJII(this.LIZIZ.LIZIZ);
        if (conversationLJII == null || !conversationLJII.isMember() || (member = conversationLJII.getMember()) == null || member.getRole() != GroupRole.OWNER.getValue()) {
            return false;
        }
        return true;
    }

    /* JADX WARN: Can't wrap try/catch for region: R(14:4|(1:6)(1:31)|7|(1:9)|10|(1:12)(1:30)|13|(7:15|(1:17)|(1:19)|39|32|35|36)(2:20|(1:28))|29|(0)|39|32|35|36) */
    /* JADX WARN: Code restructure failed: missing block: B:33:0x0096, code lost:
    
        r4 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:34:0x0097, code lost:
    
        com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, "c.s.a.u.aw.i.com8.com46", "ggrshi", "org/json/JSONException", com.bytedance.common.profilesdk.ProfileManager.VERSION);
        X.C559630LqQ.LJ(r4);
     */
    /* JADX WARN: Removed duplicated region for block: B:19:0x0066  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJ() {
        /*
            r13 = this;
            androidx.lifecycle.MutableLiveData<kotlin.Pair<com.ss.android.ugc.aweme.im.group.impl.business.dispatch.dialog.opt.PwdState, com.ss.android.ugc.aweme.im.group.api.model.dispatch.PasswordDetail>> r1 = r13.LJ
            com.ss.android.ugc.aweme.im.group.impl.business.dispatch.dialog.opt.PwdState r0 = com.ss.android.ugc.aweme.im.group.impl.business.dispatch.dialog.opt.PwdState.LOADING
            r2 = 0
            kotlin.Pair r0 = kotlin.TuplesKt.to(r0, r2)
            com.im.infra.utils.IMExtKt.setValueSafely(r1, r0)
            java.util.List<X.0ffp> r0 = r13.LIZJ
            java.lang.Object r0 = kotlin.collections.CollectionsKt.firstOrNull(r0)
            boolean r0 = r0 instanceof X.C1839150xqo
            if (r0 == 0) goto Lb9
            X.0xqa r0 = r13.LIZIZ
            java.util.Map<java.lang.String, java.lang.String> r1 = r0.LJIILJJIL
            if (r1 == 0) goto L8e
            java.lang.String r0 = "enter_method"
            java.lang.Object r4 = r1.get(r0)
        L22:
            X.0xqa r0 = r13.LIZIZ
            java.util.Map<java.lang.String, java.lang.String> r1 = r0.LJIILJJIL
            if (r1 == 0) goto L30
            java.lang.String r0 = "enter_from"
            java.lang.Object r2 = r1.get(r0)
            java.lang.String r2 = (java.lang.String) r2
        L30:
            java.util.List<X.0ffp> r0 = r13.LIZJ
            int r1 = LIZ(r0)
            android.content.Context r8 = r13.LIZ
            X.0xqa r0 = r13.LIZIZ
            java.lang.String r10 = r0.LIZIZ
            r0 = 5
            if (r1 != r0) goto L8c
            r3 = 1
        L40:
            Y.AContinuationS681S0100000_36 r5 = new Y.AContinuationS681S0100000_36
            r0 = 14
            r5.<init>(r13, r0)
            com.ss.android.ugc.aweme.im.compatible.CommonNetApi r0 = com.ss.android.ugc.aweme.im.compatible.CommonNetApiUtil.LIZ
            org.json.JSONObject r6 = new org.json.JSONObject
            r6.<init>()
            java.lang.String r0 = "chat_setting"
            boolean r0 = android.text.TextUtils.equals(r0, r2)
            java.lang.String r9 = "aweme_im_share"
            java.lang.String r1 = "35"
            if (r0 == 0) goto L68
            java.lang.String r0 = "group_invite_panel"
            boolean r0 = r0.equals(r4)
            if (r0 != 0) goto L8a
            java.lang.String r0 = "34"
        L64:
            if (r3 != 0) goto L90
            r1 = r0
            goto L90
        L68:
            java.lang.String r0 = "message"
            boolean r0 = android.text.TextUtils.equals(r0, r2)
            if (r0 != 0) goto L8a
            java.lang.String r0 = "share_panel"
            boolean r0 = android.text.TextUtils.equals(r0, r2)
            if (r0 != 0) goto L88
            java.lang.String r0 = "download_panel"
            boolean r0 = android.text.TextUtils.equals(r0, r2)
            if (r0 != 0) goto L88
            java.lang.String r0 = "long_press"
            boolean r0 = android.text.TextUtils.equals(r0, r2)
            if (r0 == 0) goto L8a
        L88:
            java.lang.String r9 = "aweme_im_create_video_share"
        L8a:
            r0 = r1
            goto L64
        L8c:
            r3 = 0
            goto L40
        L8e:
            r4 = r2
            goto L22
        L90:
            java.lang.String r0 = "secret_type"
            r6.put(r0, r1)     // Catch: org.json.JSONException -> L96
            goto La5
        L96:
            r4 = move-exception
            java.lang.String r3 = "c.s.a.u.aw.i.com8.com46"
            java.lang.String r2 = "ggrshi"
            java.lang.String r1 = "org/json/JSONException"
            java.lang.String r0 = "1"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r3, r2, r1, r0)
            X.C559630LqQ.LJ(r4)
        La5:
            com.im.platform.PlatformAbility r0 = com.im.platform.PlatformAbility.LIZIZ
            X.0xqd r7 = r0.getReflow()
            java.lang.String r11 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(r6)
            Y.AContinuationS681S0100000_36 r12 = new Y.AContinuationS681S0100000_36
            r0 = 5
            r12.<init>(r5, r0)
            r7.LIZIZ(r8, r9, r10, r11, r12)
            return
        Lb9:
            android.content.Context r3 = r13.LIZ
            X.0xqa r0 = r13.LIZIZ
            java.lang.String r2 = r0.LIZIZ
            Y.AContinuationS681S0100000_36 r1 = new Y.AContinuationS681S0100000_36
            r0 = 13
            r1.<init>(r13, r0)
            com.ss.android.ugc.aweme.im.compatible.CommonNetApiUtil.LIZJ(r3, r2, r1)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.im.group.impl.business.dispatch.dialog.opt.GroupInvitePasswordV2Helper.LJ():void");
    }

    public static int LIZ(List list) {
        AbstractC1140420ffp abstractC1140420ffp;
        if (list.size() == 1 && (abstractC1140420ffp = (AbstractC1140420ffp) CollectionsKt___CollectionsKt.firstOrNull(list)) != null) {
            return abstractC1140420ffp.LIZ;
        }
        return 2;
    }

    public final void LJFF(boolean z) {
        LJII("qq", "com.tencent.mobileqq", "group_qq_command_copy_click", this.LIZIZ.LJIILJJIL, new ALambdaS920S0100000_36(this, 182));
        if (z) {
            String str = C1848800y6N.LIZ;
            C1839010xqa c1839010xqa = this.LIZIZ;
            C1848800y6N.LJJJLIIL("group_qq_invite_click", c1839010xqa.LIZIZ, c1839010xqa.LJIILJJIL);
        }
    }

    public final void LJI(boolean z) {
        LJII("weixin", "com.tencent.mm", "group_wx_command_copy_click", this.LIZIZ.LJIILJJIL, new ALambdaS920S0100000_36(this, 183));
        if (z) {
            String str = C1848800y6N.LIZ;
            C1839010xqa c1839010xqa = this.LIZIZ;
            C1848800y6N.LJJJLIIL("group_wx_invite_click", c1839010xqa.LIZIZ, c1839010xqa.LJIILJJIL);
        }
    }

    public final void LIZLLL(String str) {
        if (!Intrinsics.areEqual(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper(), Looper.myLooper())) {
            CrashlyticsWrapper.log(4, "GroupInvitePasswordBottomSheetV2Opt", "innerClipToBoard not in main thread");
            ThreadExtensionKt.LIZ(new ALambdaS212S1100000_36(this, str, 22));
            return;
        }
        Activity activityLJ = C1740710vI2.LJ();
        if (activityLJ != null && !activityLJ.isFinishing()) {
            CrashlyticsWrapper.log(4, "GroupInvitePasswordBottomSheetV2Opt", O.C("innerClipToBoard:", str));
            try {
                TMClipboardSuiteAbWrapper.setPrimaryClip((ClipboardManager) activityLJ.getSystemService("clipboard"), TokenCert.Companion.with("bpea-im_group_invite_password_bottom_sheet"), ClipData.newPlainText("", str));
                return;
            } catch (BPEAException e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.gr.im.bu.dis6.di.op.GroupInvitePasswordV2Helper", "rea1cli1tboa", "com/bytedance/bpea/basics/BPEAException", ProfileManager.VERSION);
                this.LJII = "get_token_copy_fail";
                CrashlyticsWrapper.logException(e);
                return;
            }
        }
        this.LJII = "get_token_copy_fail";
    }

    /* JADX WARN: Removed duplicated region for block: B:41:0x008f  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x00af  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x00bb  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x00c2  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x014b  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x014e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZIZ(com.ss.android.ugc.aweme.im.sdk.detail.model.GroupShareInfo r15) {
        /*
            Method dump skipped, instructions count: 368
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.im.group.impl.business.dispatch.dialog.opt.GroupInvitePasswordV2Helper.LIZIZ(com.ss.android.ugc.aweme.im.sdk.detail.model.GroupShareInfo):void");
    }

    /* JADX WARN: Multi-variable type inference failed */
    public GroupInvitePasswordV2Helper(Context context, C1839010xqa invitePasswordParams, List<? extends AbstractC1140420ffp> inviteChannelList) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(invitePasswordParams, "invitePasswordParams");
        Intrinsics.checkNotNullParameter(inviteChannelList, "inviteChannelList");
        this.LIZ = context;
        this.LIZIZ = invitePasswordParams;
        this.LIZJ = inviteChannelList;
        this.LIZLLL = new MutableLiveData<>();
        this.LJ = new MutableLiveData<>();
    }

    public final void LJII(String str, String str2, String str3, Map<String, String> map, Function1<? super Boolean, Unit> function1) {
        String str4;
        boolean zIsInstalledApp = ToolUtils.isInstalledApp(this.LIZ, str2);
        if (zIsInstalledApp) {
            C1754270vdu.LIZ().getProxy().shareToTargetChannel(this.LIZ, str);
        }
        function1.invoke(Boolean.valueOf(zIsInstalledApp));
        String str5 = C1848800y6N.LIZ;
        String str6 = this.LIZIZ.LIZIZ;
        if (zIsInstalledApp) {
            str4 = "success";
        } else {
            str4 = "fail";
        }
        C1848800y6N.LJJJLL(str3, str6, LIZJ(), map, str4, null);
    }
}
