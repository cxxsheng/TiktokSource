package com.ss.android.ugc.aweme.profile.edit.fragment.module;

import X.AnonymousClass1082;
import X.C0L5Q;
import X.C0XNL;
import X.C107W;
import X.C10M9;
import X.C10RI;
import X.C511310Jug;
import X.C541710L6g;
import X.InterfaceC192358107d;
import X.InterfaceC192359107e;
import Y.AObjectS175S0100000_38;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.popviewmanager.PopViewManager;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.model.TextExtraStruct;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.aweme.profile.edit.fragment.ProfileEditFragmentV2;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.profile.ui.ProfileEditSignatureFragment;
import com.ss.android.ugc.aweme.profile.ui.ProfileEditSignatureFragmentNew;
import com.ss.android.ugc.aweme.profile.util.ProfileDynamicTextHelper;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import defpackage.v2;
import java.util.ArrayList;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.ALambdaS869S0100000_38;
import kotlin.jvm.internal.ALambdaS922S0100000_38;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes33.dex */
public final class SignatureItemModule extends C107W {
    public ProfileEditSignatureFragment f;
    public final AObjectS175S0100000_38 g = new AObjectS175S0100000_38(this, 119);

    @Override // X.C107W
    public final boolean LJIIJ(User user) {
        Intrinsics.checkNotNullParameter(user, "user");
        return true;
    }

    @Override // X.C107W
    public final void LJIIIZ() {
        LIZLLL().g.removeObserver(this.g);
    }

    @Override // X.C107W
    public final void LJIIIIZZ() {
        LIZLLL().g.observeForever(this.g);
        LIZLLL().h.observe(LIZIZ(), new C511310Jug(new ALambdaS922S0100000_38(this, 679)));
        LIZLLL().c.observe(LIZIZ(), new C511310Jug(new ALambdaS922S0100000_38(this, 680)));
    }

    @Override // X.C107W, android.view.View.OnClickListener
    public final void onClick(View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LJIIJJI(this, view);
        } else {
            OperateMonitor.onClick(view, SignatureItemModule.class.getName());
            LJIIJJI(this, view);
        }
    }

    @Override // X.C107W
    public final void LJI(User user) {
        Intrinsics.checkNotNullParameter(user, "user");
        LIZJ().setLeftText(C541710L6g.LIZIZ());
        LIZJ().setHintText(ProfileDynamicTextHelper.LIZ(ProfileDynamicTextHelper.ProfileDynamicText.EDIT_SIGNATURE));
        LJIIL(user);
        LJII("edit_profile_signature_show");
    }

    public final void LJIIL(User user) {
        String string;
        String signature = user.getSignature();
        if (signature == null || TextUtils.isEmpty(signature)) {
            string = "";
        } else {
            StringBuilder sb = new StringBuilder();
            int length = signature.length();
            for (int i = 0; i < length; i++) {
                if (signature.charAt(i) != '\n') {
                    sb.append(signature.charAt(i));
                }
            }
            string = sb.toString();
            Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        }
        if (TextUtils.isEmpty(string)) {
            LIZJ().setRightText("");
        } else {
            LIZJ().setRightText(string);
        }
    }

    public static void LJIIJJI(final SignatureItemModule signatureItemModule, View view) {
        String simpleName;
        FragmentManager supportFragmentManager;
        FragmentManager supportFragmentManager2;
        signatureItemModule.LJII("edit_profile_signature_click");
        User curUser = AccountProxyService.userService().getCurUser();
        if (!C10M9.LIZ(signatureItemModule.LIZIZ().getContext(), curUser, true)) {
            if (!C10RI.LJJIIJZLJL(curUser)) {
                ProfileEditSignatureFragment profileEditSignatureFragmentNewInstance = ProfileEditSignatureFragment.newInstance(curUser.getSignature());
                profileEditSignatureFragmentNewInstance.setUserVisibleHint(true);
                profileEditSignatureFragmentNewInstance.setOnSignatureUpdatedListener(new InterfaceC192358107d() { // from class: X.107b
                    @Override // X.InterfaceC192358107d
                    public final void LIZ(String str) {
                        AnonymousClass1082 anonymousClass1082LIZ = this.LIZ.LIZ();
                        if (str == null) {
                            str = "";
                        }
                        AnonymousClass1082.LJII(anonymousClass1082LIZ, str);
                    }
                });
                FragmentActivity activity = signatureItemModule.LIZIZ().getActivity();
                if (activity != null && (supportFragmentManager2 = activity.getSupportFragmentManager()) != null) {
                    profileEditSignatureFragmentNewInstance.show(supportFragmentManager2, "EditSignatureDialog");
                }
                signatureItemModule.f = profileEditSignatureFragmentNewInstance;
            } else {
                C0L5Q c0l5q = ProfileEditSignatureFragmentNew.Companion;
                String signature = curUser.getSignature();
                List<TextExtraStruct> signatureExtraList = curUser.getSignatureExtraList();
                c0l5q.getClass();
                ProfileEditSignatureFragmentNew profileEditSignatureFragmentNewLIZ = C0L5Q.LIZ(signature, signatureExtraList);
                profileEditSignatureFragmentNewLIZ.setUserVisibleHint(true);
                profileEditSignatureFragmentNewLIZ.setMUpdateListener(new InterfaceC192359107e() { // from class: X.1083
                    @Override // X.InterfaceC192359107e
                    public final void LIZ(String newSignature, ArrayList<TextExtraStruct> newTextExtraStruct) {
                        int i;
                        boolean z;
                        Intrinsics.checkNotNullParameter(newSignature, "newSignature");
                        Intrinsics.checkNotNullParameter(newTextExtraStruct, "newTextExtraStruct");
                        AnonymousClass1082 anonymousClass1082LIZ = this.LIZ.LIZ();
                        anonymousClass1082LIZ.getClass();
                        User curUser2 = AccountProxyService.userService().getCurUser();
                        new ArrayList();
                        List<TextExtraStruct> arrayList = new ArrayList<>();
                        if (curUser2.getSignatureExtraList() != null && (arrayList = curUser2.getSignatureExtraList()) == null) {
                            arrayList = CollectionsKt__CollectionsKt.emptyList();
                        }
                        if (!C541710L6g.LIZJ(newSignature, curUser2.getSignature(), arrayList, newTextExtraStruct)) {
                            int length = newSignature.length() - 1;
                            int i2 = 0;
                            boolean z2 = false;
                            while (i2 <= length) {
                                if (!z2) {
                                    i = i2;
                                } else {
                                    i = length;
                                }
                                if (Intrinsics.compare((int) newSignature.charAt(i), 32) <= 0) {
                                    z = true;
                                } else {
                                    z = false;
                                }
                                if (!z2) {
                                    if (!z) {
                                        z2 = true;
                                    } else {
                                        i2++;
                                    }
                                } else if (!z) {
                                    break;
                                } else {
                                    length--;
                                }
                            }
                            String string = newSignature.subSequence(i2, length + 1).toString();
                            int length2 = string.length() - 1;
                            if (length2 >= 0 && string.charAt(length2) == '\n') {
                                string = string.substring(0, length2);
                                Intrinsics.checkNotNullExpressionValue(string, "substring(...)");
                            }
                            anonymousClass1082LIZ.h = "signature";
                            anonymousClass1082LIZ.f3861m = string;
                            anonymousClass1082LIZ.g.updateSignature(string, newTextExtraStruct);
                            anonymousClass1082LIZ.b.showLoading();
                            return;
                        }
                        if (C1329300kaT.LIZIZ) {
                            EventBusWrapper.post(new C1396490mKq(false, ""));
                        }
                        anonymousClass1082LIZ.f.LJ = null;
                    }
                });
                signatureItemModule.f = profileEditSignatureFragmentNewLIZ;
                FragmentActivity activity2 = signatureItemModule.LIZIZ().getActivity();
                if (activity2 != null && (supportFragmentManager = activity2.getSupportFragmentManager()) != null) {
                    profileEditSignatureFragmentNewLIZ.show(supportFragmentManager, "EditSignatureDialog");
                }
            }
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(signatureItemModule.toString());
                sb.append(',');
                if (view == null) {
                    simpleName = null;
                } else {
                    simpleName = view.getClass().getSimpleName();
                }
                sb.append(simpleName);
                sb.append(',');
                sb.append(strLIZ);
                C0XNL.LIZJ.LIZ(sb.toString());
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.pr.edi.fra.mod.SignatureItemModule", "com_ss_android_ugc_aweme_profile_edit_fragment_module_SignatureItemModule_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    @Override // X.C107W
    public final void LJFF(ProfileEditFragmentV2 fragment, ViewGroup viewGroup, AnonymousClass1082 committer) {
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        Intrinsics.checkNotNullParameter(viewGroup, "viewGroup");
        Intrinsics.checkNotNullParameter(committer, "committer");
        super.LJFF(fragment, viewGroup, committer);
        LifecycleOwner viewLifecycleOwner = fragment.getViewLifecycleOwner();
        Intrinsics.checkNotNullExpressionValue(viewLifecycleOwner, "getViewLifecycleOwner(...)");
        PopViewManager.LJIIIIZZ(viewLifecycleOwner, new String[]{"SignatureOptBubbleRegistry"}, new ALambdaS869S0100000_38(this, 542));
    }
}
