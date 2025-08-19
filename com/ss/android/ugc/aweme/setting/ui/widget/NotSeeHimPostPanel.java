package com.ss.android.ugc.aweme.setting.ui.widget;

import X.C00EP;
import X.C1232420i4D;
import X.C192188100p;
import X.C19294910Tw;
import X.C19315810an;
import X.C1DCZ;
import X.C831970Wdc;
import X.DialogInterfaceOnDismissListenerC19302910Wy;
import X.InterfaceC19380410lD;
import Y.AConsumerS125S0100000_38;
import Y.AFunctionS470S0100000_38;
import android.content.Context;
import android.content.DialogInterface;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import com.GlobalProxyLancet;
import com.bytedance.dux.panel.DuxBasicPanel;
import com.bytedance.dux.toast.DuxToastV2;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.FrescoHelper;
import com.ss.android.ugc.aweme.base.ui.SmartAvatarBorderView;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.privacy.service.PrivacyPermissionService;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.setting.ab.NotSeeHimPostPanelConfig;
import com.ss.android.ugc.aweme.setting.ab.NotSeeHimPostPanelConfigSettings;
import com.ss.android.ugc.aweme.setting.ui.widget.NotSeeHimPostPanel;
import com.ss.android.ugc.aweme.userservice.api.BlockUserResponse;
import com.ss.android.ugc.aweme.userservice.api.UserNameUtils;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.aweme.utils.ViewExtensionFunctionsKt;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.schedulers.Schedulers;
import java.util.Arrays;
import kotlin.Lazy;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AFLambdaS396S0000000_38;
import kotlin.jvm.internal.ALambdaS130S0101000_29;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes33.dex */
public final class NotSeeHimPostPanel {
    public static boolean LIZ;
    public static DuxBasicPanel LIZIZ;

    public static boolean LIZIZ(User user) {
        String uid = null;
        if (PrivacyPermissionService.LIZIZ.LJJ()) {
            if (user == null || !C19315810an.LJIIIZ(user)) {
                InterfaceC19380410lD interfaceC19380410lDLIZ = C1DCZ.LIZIZ.LIZ();
                if (user != null) {
                    uid = user.getUid();
                }
                if (!interfaceC19380410lDLIZ.LIZIZ("NotSeeHimPostPanel", uid)) {
                    return false;
                }
            }
            return true;
        }
        InterfaceC19380410lD interfaceC19380410lDLIZ2 = C1DCZ.LIZIZ.LIZ();
        if (user != null) {
            uid = user.getUid();
        }
        return interfaceC19380410lDLIZ2.LIZIZ("NotSeeHimPostPanel", uid);
    }

    public static void LIZ(final Context context, final User user, final Function2 function2) {
        boolean z;
        final boolean z2;
        LIZ = true;
        if (user != null && user.userNotSee == 1) {
            z = true;
        } else {
            z = false;
        }
        final int i = 2;
        if (user != null && C192188100p.LIZ(2, user) == 1) {
            z2 = true;
        } else {
            z2 = false;
        }
        final boolean zLIZIZ = LIZIZ(user);
        if (zLIZIZ && z) {
            i = 4;
        }
        Observable.just(user).map(new AFunctionS470S0100000_38(new ALambdaS130S0101000_29(user, i, 3), 28)).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS125S0100000_38((Function1) new Function1<BlockUserResponse, Unit>() { // from class: com.ss.android.ugc.aweme.setting.ui.widget.NotSeeHimPostPanel$requestBlock$2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(BlockUserResponse blockUserResponse) {
                User user2;
                String uid;
                String uid2;
                String uid3;
                int i2 = i;
                if (i2 != 2) {
                    if (i2 == 4) {
                        User user3 = user;
                        if (user3 != null) {
                            C192188100p.LIZIZ(user3, 2, 1);
                        }
                        User user4 = user;
                        if (user4 != null && (uid3 = user4.getUid()) != null) {
                            EventBusWrapper.post(new C1232420i4D(uid3, i, 1));
                        }
                        Function2<Boolean, Integer, Unit> function22 = function2;
                        if (function22 != null) {
                            function22.invoke(Boolean.TRUE, Integer.valueOf(i));
                        }
                        DuxToastV2.makeShowSystemToast$default(DuxToastV2.INSTANCE, context, C19294910Tw.LJII(user, "已设置\"不看他(她)的内容\""), null, null, 0, false, null, false, 252, null);
                    }
                } else {
                    User user5 = user;
                    if (user5 != null) {
                        user5.userNotSee = 1;
                    }
                    boolean z3 = C00EP.LIZ;
                    if (z3 && user5 != null && (uid2 = user5.getUid()) != null) {
                        EventBusWrapper.post(new C1232420i4D(uid2, i, 1));
                    }
                    if (zLIZIZ && !z2) {
                        if (!z3 && (user2 = user) != null && (uid = user2.getUid()) != null) {
                            EventBusWrapper.post(new C1232420i4D(uid, i, 1));
                        }
                        NotSeeHimPostPanel.LIZ(context, user, function2);
                    } else {
                        Function2<Boolean, Integer, Unit> function23 = function2;
                        if (function23 != null) {
                            function23.invoke(Boolean.TRUE, Integer.valueOf(i));
                        }
                        DuxToastV2.makeShowSystemToast$default(DuxToastV2.INSTANCE, context, C19294910Tw.LJII(user, "已设置\"不看他(她)的内容\""), null, null, 0, false, null, false, 252, null);
                    }
                }
                return Unit.INSTANCE;
            }
        }, 139), new AConsumerS125S0100000_38((Function1) new Function1<Throwable, Unit>() { // from class: com.ss.android.ugc.aweme.setting.ui.widget.NotSeeHimPostPanel$requestBlock$3
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(Throwable th) {
                Function2<Boolean, Integer, Unit> function22 = function2;
                if (function22 != null) {
                    function22.invoke(Boolean.FALSE, Integer.valueOf(i));
                }
                DuxToastV2.makeShowSystemToast$default(DuxToastV2.INSTANCE, context, "操作失败，请稍后重试", null, null, 0, false, null, false, 252, null);
                return Unit.INSTANCE;
            }
        }, 139));
    }

    public static void LIZJ(final Context context, final Aweme aweme, final String enterFrom, final String enterMethod) {
        User author;
        FragmentActivity fragmentActivity;
        FragmentManager supportFragmentManager;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        Intrinsics.checkNotNullParameter(enterMethod, "enterMethod");
        if ((context instanceof FragmentActivity) && aweme != null && (author = aweme.getAuthor()) != null) {
            DuxBasicPanel duxBasicPanel = LIZIZ;
            if ((duxBasicPanel == null || !duxBasicPanel.isVisible()) && (fragmentActivity = (FragmentActivity) context) != null && (supportFragmentManager = fragmentActivity.getSupportFragmentManager()) != null) {
                View viewInflate = LayoutInflater.from(context).inflate(R.layout.__res_0x7f0d29f6, (ViewGroup) null);
                Intrinsics.checkNotNull(viewInflate);
                TextView textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.tv_title);
                Lazy lazy = NotSeeHimPostPanelConfigSettings.LIZIZ;
                String title = ((NotSeeHimPostPanelConfig) lazy.getValue()).getTitle();
                if (title == null) {
                    title = "确定不看 @%s 的内容？";
                }
                Object[] objArr = new Object[1];
                String strLIZIZ = UserNameUtils.LIZIZ(author, "");
                if (strLIZIZ == null) {
                    strLIZIZ = C19294910Tw.LIZJ(author, true, true);
                }
                objArr[0] = strLIZIZ;
                String str = String.format(title, Arrays.copyOf(objArr, 1));
                Intrinsics.checkNotNullExpressionValue(str, "format(...)");
                textView.setText(str);
                TextView textView2 = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.tv_subtitle);
                String subTitle = ((NotSeeHimPostPanelConfig) lazy.getValue()).getSubTitle();
                if (subTitle == null) {
                    subTitle = "将不再为你推荐他(她)的内容，你可以在对方主页随时修改该设置";
                }
                textView2.setText(C19294910Tw.LJII(author, subTitle));
                SmartAvatarBorderView smartAvatarBorderView = (SmartAvatarBorderView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.f1w);
                FrescoHelper.LIZJ(smartAvatarBorderView, author.getAvatarLarger());
                smartAvatarBorderView.setBorderColor(R.color.LineReverse2);
                smartAvatarBorderView.setBorderWidth(1);
                SmartAvatarBorderView smartAvatarBorderView2 = (SmartAvatarBorderView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.fiw);
                if (smartAvatarBorderView2 != null) {
                    smartAvatarBorderView2.setActualImageResource(R.drawable.__res_0x7f084e5b);
                    smartAvatarBorderView2.setBorderColor(R.color.__res_0x7f060121);
                    smartAvatarBorderView2.setBorderWidth(3);
                }
                Intrinsics.checkNotNullExpressionValue(viewInflate, "apply(...)");
                DuxBasicPanel.Builder builder = new DuxBasicPanel.Builder(0, false, false, null, null, false, false, false, null, false, null, null, false, false, null, false, false, null, false, 524287, null);
                builder.header(new C831970Wdc(context, true));
                builder.content(viewInflate);
                builder.allowHeaderFloating(true);
                DialogInterfaceOnDismissListenerC19302910Wy listener = new DialogInterface.OnDismissListener() { // from class: X.10Wy
                    @Override // android.content.DialogInterface.OnDismissListener
                    public final void onDismiss(DialogInterface dialogInterface) {
                        NotSeeHimPostPanel.LIZIZ = null;
                    }
                };
                builder.getClass();
                Intrinsics.checkNotNullParameter(listener, "listener");
                builder.LJIIJJI = listener;
                builder.autoSwitchDayNight(true);
                builder.adaptNavBarColor(true, null);
                builder.useToneBg(false);
                DuxBasicPanel duxBasicPanelBuild = builder.build();
                LIZIZ = duxBasicPanelBuild;
                TextView textView3 = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.cnr);
                String negativeBtnText = ((NotSeeHimPostPanelConfig) lazy.getValue()).getNegativeBtnText();
                if (negativeBtnText == null) {
                    negativeBtnText = "取消";
                }
                textView3.setText(negativeBtnText);
                Intrinsics.checkNotNull(textView3);
                ViewExtensionFunctionsKt.onDebounceClick(500L, textView3, AFLambdaS396S0000000_38.get$arr$(521));
                TextView textView4 = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.cl__res_0x7f0a157d);
                String positiveBtnText = ((NotSeeHimPostPanelConfig) lazy.getValue()).getPositiveBtnText();
                if (positiveBtnText == null) {
                    positiveBtnText = "确定";
                }
                textView4.setText(positiveBtnText);
                Intrinsics.checkNotNull(textView4);
                ViewExtensionFunctionsKt.onDebounceClick(500L, textView4, new Function1<View, Unit>() { // from class: com.ss.android.ugc.aweme.setting.ui.widget.NotSeeHimPostPanel$initBottomButton$2$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(1);
                    }

                    /* JADX WARN: Removed duplicated region for block: B:15:0x0034 A[PHI: r8 r13
                      0x0034: PHI (r8v4 boolean) = (r8v1 boolean), (r8v0 boolean) binds: [B:68:0x012a, B:14:0x0032] A[DONT_GENERATE, DONT_INLINE]
                      0x0034: PHI (r13v18 boolean) = (r13v1 boolean), (r13v19 boolean) binds: [B:68:0x012a, B:14:0x0032] A[DONT_GENERATE, DONT_INLINE]] */
                    /* JADX WARN: Removed duplicated region for block: B:67:0x0129 A[PHI: r13
                      0x0129: PHI (r13v1 boolean) = (r13v0 boolean), (r13v19 boolean), (r13v19 boolean) binds: [B:65:0x0125, B:12:0x002b, B:14:0x0032] A[DONT_GENERATE, DONT_INLINE]] */
                    @Override // kotlin.jvm.functions.Function1
                    /*
                        Code decompiled incorrectly, please refer to instructions dump.
                        To view partially-correct add '--show-bad-code' argument
                    */
                    public /* bridge */ /* synthetic */ kotlin.Unit invoke(android.view.View r26) {
                        /*
                            Method dump skipped, instructions count: 303
                            To view this dump add '--comments-level debug' option
                        */
                        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.setting.ui.widget.NotSeeHimPostPanel$initBottomButton$2$1.invoke(java.lang.Object):java.lang.Object");
                    }
                });
                duxBasicPanelBuild.show(supportFragmentManager, "NotSeeHimPostPanel");
            }
        }
    }
}
