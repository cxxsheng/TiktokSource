package com.ss.android.ugc.aweme.privacy.partsee;

import X.C0G80;
import X.C10W6;
import X.C19920612q9;
import X.C19920712qA;
import X.C1D8Q;
import X.C21629519e6;
import X.C2255381D9h;
import X.C471110ISs;
import X.C963310b4A;
import Y.ACListenerS567S0100000_48;
import android.content.Context;
import android.content.DialogInterface;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.dmt.ui.dialog.DmtDialog;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.keva.Keva;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.PrivateUrlModel;
import com.ss.android.ugc.aweme.feed.model.utils.AwemeStatusUtils;
import com.ss.android.ugc.aweme.privacy.IPartlySeeService;
import com.ss.android.ugc.aweme.privacy.VideoPermissionChangeHelper;
import com.ss.android.ugc.aweme.privacy.model.PartSeeListBean;
import com.ss.android.ugc.aweme.privacy.service.PrivacyPermissionService;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.utils.ActivityStack;
import java.util.Collection;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes44.dex */
public final class PartlySeeServiceImpl implements IPartlySeeService {
    public static volatile PartlySeeServiceImpl LIZ;

    public static PartlySeeServiceImpl LIZIZ() {
        if (LIZ == null) {
            synchronized (PartlySeeServiceImpl.class) {
                if (LIZ == null) {
                    LIZ = new PartlySeeServiceImpl();
                }
            }
        }
        return LIZ;
    }

    @Override // com.ss.android.ugc.aweme.privacy.IPartlySeeService
    public final boolean LJIIIIZZ() {
        return false;
    }

    @Override // com.ss.android.ugc.aweme.privacy.IPartlySeeService
    public final boolean LIZJ(Aweme aweme) {
        String aid = aweme.getAid();
        if (aid == null || aid.length() == 0) {
            return true;
        }
        return CollectionsKt___CollectionsKt.contains(C963310b4A.LIZ, aweme.getAid());
    }

    @Override // com.ss.android.ugc.aweme.privacy.IPartlySeeService
    public final boolean LJII(Aweme aweme) {
        if (aweme != null && aweme.getAuthor() != null && PrivacyPermissionService.LIZIZ.LIZ(aweme) && C10W6.LJIL(aweme.getAuthor())) {
            int i = C471110ISs.LIZ;
            return true;
        }
        return false;
    }

    public static boolean LIZ(Aweme aweme) {
        User author;
        if (!C21629519e6.LJJJZ(aweme)) {
            AwemeStatusUtils.INSTANCE.getClass();
            if (!AwemeStatusUtils.LIZ(aweme) && PrivacyPermissionService.LIZIZ.LJJIJIL(aweme)) {
                if (aweme != null) {
                    author = aweme.getAuthor();
                } else {
                    author = null;
                }
                if (C10W6.LJIL(author) && (aweme == null || aweme.getAwemeType() != 122)) {
                    return true;
                }
            }
        }
        return false;
    }

    public static boolean LJIIJ(Aweme aweme) {
        if (aweme != null && !C21629519e6.LJJJZ(aweme)) {
            AwemeStatusUtils.INSTANCE.getClass();
            if (!AwemeStatusUtils.LIZ(aweme)) {
                int i = C471110ISs.LIZ;
                if (C10W6.LJIL(aweme.getAuthor())) {
                    PrivacyPermissionService privacyPermissionService = PrivacyPermissionService.LIZIZ;
                    if ((privacyPermissionService.LJII(aweme) || privacyPermissionService.LIZ(aweme)) && aweme.getAwemeType() != 122) {
                        return true;
                    }
                    return false;
                }
                return false;
            }
            return false;
        }
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x007e  */
    @Override // com.ss.android.ugc.aweme.privacy.IPartlySeeService
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZLLL(X.C14R0 r9) {
        /*
            r8 = this;
            java.lang.String r0 = "action"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r9, r0)
            com.ss.android.ugc.aweme.feed.model.Aweme r0 = r9.LIZ
            boolean r0 = LJIIJ(r0)
            if (r0 != 0) goto L1b
            com.ss.android.ugc.aweme.feed.model.Aweme r0 = r9.LIZ
            boolean r0 = LIZ(r0)
            if (r0 != 0) goto L1b
            kotlin.jvm.functions.Function0<kotlin.Unit> r0 = r9.LIZLLL
            r0.invoke()
        L1a:
            return
        L1b:
            com.ss.android.ugc.aweme.privacy.partsee.PartSeeManager r0 = com.ss.android.ugc.aweme.privacy.partsee.PartSeeManager.LIZ
            r0.getClass()
            com.bytedance.ies.ugc.appcontext.AppContextManager r1 = com.bytedance.ies.ugc.appcontext.AppContextManager.INSTANCE
            android.content.Context r0 = r1.getApplicationContext()
            boolean r0 = com.ss.android.ugc.aweme.utils.NetworkUtils.isNetworkAvailable(r0)
            if (r0 != 0) goto L3a
            android.content.Context r1 = r1.getApplicationContext()
            java.lang.String r0 = "网络不佳"
            com.bytedance.ies.dmt.ui.toast.DmtToast r0 = com.bytedance.ies.dmt.ui.toast.DmtToast.makeNeutralToast(r1, r0)
            r0.show()
            return
        L3a:
            com.ss.android.ugc.aweme.feed.model.Aweme r7 = r9.LIZ
            if (r7 == 0) goto L1a
            X.1D8e r6 = new X.1D8e
            r6.<init>()
            X.0d0w r0 = r9.LIZIZ
            java.util.List<com.ss.android.ugc.aweme.profile.model.User> r0 = r0.LIZIZ
            boolean r0 = com.bytedance.common.utility.collection.CollectionUtils.isEmpty(r0)
            r5 = 1
            java.lang.String r4 = ""
            if (r0 != 0) goto L7e
            X.0d0w r0 = r9.LIZIZ
            java.util.List<com.ss.android.ugc.aweme.profile.model.User> r1 = r0.LIZIZ
            r3 = 0
            if (r1 == 0) goto L7e
            java.util.ArrayList r2 = new java.util.ArrayList
            r0 = 10
            int r0 = kotlin.collections.CollectionsKt.collectionSizeOrDefault(r1, r0)
            r2.<init>(r0)
            java.util.Iterator r1 = r1.iterator()
        L66:
            boolean r0 = r1.hasNext()
            if (r0 == 0) goto L80
            java.lang.Object r0 = r1.next()
            com.ss.android.ugc.aweme.profile.model.User r0 = (com.ss.android.ugc.aweme.profile.model.User) r0
            if (r0 == 0) goto L7c
            java.lang.String r0 = r0.getUid()
        L78:
            r2.add(r0)
            goto L66
        L7c:
            r0 = r3
            goto L78
        L7e:
            r1 = r4
            goto L8f
        L80:
            boolean r0 = r2.isEmpty()
            if (r0 != 0) goto L7e
            java.lang.String r1 = com.ss.android.ugc.aweme.utils.GsonUtil.toJson(r2)
            java.lang.String r0 = "toJson(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r0)
        L8f:
            r6.LIZ = r1
            r6.LIZIZ = r4
            com.ss.android.ugc.aweme.privacy.service.PrivacyPermissionService r0 = com.ss.android.ugc.aweme.privacy.service.PrivacyPermissionService.LIZIZ
            boolean r0 = r0.LIZ(r7)
            if (r0 != 0) goto L9c
            r5 = 2
        L9c:
            r6.LIZLLL = r5
            X.0d0w r0 = r9.LIZIZ
            com.ss.android.ugc.aweme.privacy.PartSeeScene r1 = r0.LIZ
            com.ss.android.ugc.aweme.privacy.PartSeeScene r0 = com.ss.android.ugc.aweme.privacy.PartSeeScene.DIGG
            if (r1 != r0) goto L1a
            kotlin.jvm.internal.ALambdaS925S0100000_41 r1 = new kotlin.jvm.internal.ALambdaS925S0100000_41
            r0 = 100
            r1.<init>(r9, r0)
            X.14vR r0 = X.C20463114vS.LIZ(r7, r6, r1)
            com.ss.android.ugc.aweme.privacy.VideoPermissionChangeHelper.LIZIZ(r0)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.privacy.partsee.PartlySeeServiceImpl.LIZLLL(X.14R0):void");
    }

    @Override // com.ss.android.ugc.aweme.privacy.IPartlySeeService
    public final void LJI(C1D8Q authorizeAndShareAction) {
        String str;
        String aid;
        Intrinsics.checkNotNullParameter(authorizeAndShareAction, "authorizeAndShareAction");
        Aweme aweme = authorizeAndShareAction.LIZ;
        if (aweme != null && (aid = aweme.getAid()) != null && aid.length() > 0) {
            C963310b4A.LIZ.add(aid);
        }
        if (LIZ(authorizeAndShareAction.LIZ)) {
            String str2 = C19920612q9.LIZIZ;
            if (C19920712qA.LIZ().LIZ.getInt("privacy_close_friends_count", 0) < C471110ISs.LIZIZ) {
                PartSeeManager.LIZ.getClass();
                if (AccountProxyService.userService().getCurUser().isSecret()) {
                    str = "你正在分享密友可见作品，若对方没有查看权限，作品将转为部分可见，并可被选中粉丝查看。";
                } else {
                    str = "你正在分享密友可见作品，若对方没有查看权限，作品将转为部分可见，并可被选中用户查看。";
                }
                DmtDialog.Builder builder = new DmtDialog.Builder(ActivityStack.getTopActivity());
                builder.setMessage(str);
                builder.setNegativeButton("取消分享", new DialogInterface.OnClickListener() { // from class: X.1D8f
                    @Override // android.content.DialogInterface.OnClickListener
                    public final void onClick(DialogInterface dialogInterface, int i) {
                    }
                });
                builder.setPositiveButton("确定", new ACListenerS567S0100000_48(authorizeAndShareAction, 7));
                builder.create().showDmtDialog();
                Keva keva = C19920712qA.LIZ().LIZ;
                keva.storeInt("privacy_close_friends_count", keva.getInt("privacy_close_friends_count", 0) + 1);
                return;
            }
            PartSeeManager.LIZ.getClass();
            PartSeeManager.LIZ(authorizeAndShareAction);
            return;
        }
        if (LJIIJ(authorizeAndShareAction.LIZ)) {
            String str3 = C19920612q9.LIZIZ;
            if (C19920712qA.LIZ().LIZ.getInt("privacy_partly_see_count", 0) < C471110ISs.LIZIZ && PrivacyPermissionService.LIZIZ.LIZ(authorizeAndShareAction.LIZ)) {
                if (AccountProxyService.userService().getCurUser().isSecret()) {
                    PartSeeManager.LIZ.getClass();
                    DmtDialog.Builder builder2 = new DmtDialog.Builder(ActivityStack.getTopActivity());
                    builder2.setMessage(AppContextManager.INSTANCE.getApplicationContext().getString(R.string.__res_0x7f116c10));
                    builder2.setNegativeButton("取消分享", new DialogInterface.OnClickListener() { // from class: X.05W1
                        @Override // android.content.DialogInterface.OnClickListener
                        public final void onClick(DialogInterface dialogInterface, int i) {
                            try {
                                dialogInterface.dismiss();
                            } catch (Exception e) {
                                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.pri.partsee.PartSeeManager$showSecretDialog$dialog$1", "ocl", "java/lang/Exception", ProfileManager.VERSION);
                                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                            }
                        }
                    });
                    builder2.setPositiveButton("确定", new ACListenerS567S0100000_48(authorizeAndShareAction, 8));
                    builder2.create().showDmtDialog();
                    Keva keva2 = C19920712qA.LIZ().LIZ;
                    keva2.storeInt("privacy_partly_see_count", keva2.getInt("privacy_partly_see_count", 0) + 1);
                    return;
                }
                PartSeeManager.LIZ.getClass();
                DmtDialog.Builder builder3 = new DmtDialog.Builder(ActivityStack.getTopActivity());
                builder3.setMessage(AppContextManager.INSTANCE.getApplicationContext().getString(R.string.__res_0x7f116c0f));
                builder3.setNegativeButton("取消分享", new DialogInterface.OnClickListener() { // from class: X.05W0
                    @Override // android.content.DialogInterface.OnClickListener
                    public final void onClick(DialogInterface dialogInterface, int i) {
                        try {
                            dialogInterface.dismiss();
                        } catch (Exception e) {
                            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.pri.partsee.PartSeeManager$showFirstChangeToPartSeeDialog$dialog$1", "ocl", "java/lang/Exception", ProfileManager.VERSION);
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                        }
                    }
                });
                builder3.setPositiveButton("确定", new ACListenerS567S0100000_48(authorizeAndShareAction, 6));
                builder3.create().showDmtDialog();
                Keva keva3 = C19920712qA.LIZ().LIZ;
                keva3.storeInt("privacy_partly_see_count", keva3.getInt("privacy_partly_see_count", 0) + 1);
                return;
            }
            PartSeeManager.LIZ.getClass();
            PartSeeManager.LIZ(authorizeAndShareAction);
            return;
        }
        authorizeAndShareAction.LIZJ.invoke();
    }

    @Override // com.ss.android.ugc.aweme.privacy.IPartlySeeService
    public final void LJIIIZ(Aweme aweme, final PrivateUrlModel privateUrlModel) {
        Intrinsics.checkNotNullParameter(privateUrlModel, "privateUrlModel");
        if (aweme == null) {
            return;
        }
        final Context applicationContext = AppContextManager.INSTANCE.getApplicationContext();
        C2255381D9h c2255381D9h = new C2255381D9h(applicationContext) { // from class: X.1D8P
            @Override // X.C2255381D9h, X.C2244551CmQ, X.InterfaceC410620Fwf
            public final void onFailed(Exception e) {
                Intrinsics.checkNotNullParameter(e, "e");
            }

            @Override // X.C2255381D9h, X.C2244551CmQ, X.InterfaceC410620Fwf
            public final void onSuccess() {
                super.onSuccess();
            }
        };
        c2255381D9h.LJJJJL(4, aweme);
        c2255381D9h.bindModel(new C0G80<PrivateUrlModel>() { // from class: X.0G0U
            @Override // X.C0G80
            public final boolean checkParams(Object... params) {
                Intrinsics.checkNotNullParameter(params, "params");
                return true;
            }

            @Override // X.C0G80
            public final PrivateUrlModel getData() {
                return privateUrlModel;
            }
        });
        c2255381D9h.onSuccess();
    }

    @Override // com.ss.android.ugc.aweme.privacy.IPartlySeeService
    public final void LJ(Aweme aweme, int i, Function0<Unit> function0) {
        new PartSeeListBean();
        VideoPermissionChangeHelper.LIZ(aweme, i, function0);
    }

    @Override // com.ss.android.ugc.aweme.privacy.IPartlySeeService
    public final void LJFF(Aweme aweme, List<? extends User> list, int i, Function0<Unit> function0) {
        List<User> mutableList;
        PartSeeListBean partSeeListBean = new PartSeeListBean();
        if (list != null) {
            mutableList = CollectionsKt___CollectionsKt.toMutableList((Collection) list);
        } else {
            mutableList = null;
        }
        partSeeListBean.setUserList(mutableList);
        VideoPermissionChangeHelper.LIZJ(aweme, partSeeListBean, function0, i);
    }
}
