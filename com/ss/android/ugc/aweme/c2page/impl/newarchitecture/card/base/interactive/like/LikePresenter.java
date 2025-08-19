package com.ss.android.ugc.aweme.c2page.impl.newarchitecture.card.base.interactive.like;

import X.AbstractC2204171B8i;
import X.C0VSS;
import X.C1BBR;
import X.C1BC6;
import X.C2204371B9c;
import X.C2204521B9r;
import Y.ACListenerS4S0300000_2;
import android.content.Context;
import android.os.Bundle;
import android.view.View;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.core.graphics.drawable.DrawableCompat;
import com.GlobalProxyLancet;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.ug.UGFileUtilsKt;
import com.bytedance.ies.dmt.ui.toast.DmtToast;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.c2page.impl.viewmodel.DislikeVM;
import com.ss.android.ugc.aweme.experiment.DiggNotCheckLoginExperiment;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeStatistics;
import com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.desclayermaskv2.utils.UtilsKt;
import com.ss.android.ugc.aweme.live.utils.AwemeUtilsKt;
import com.ss.android.ugc.aweme.privacy.service.PrivacyPermissionService;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.aweme.utils.NetworkUtils;
import com.ss.android.ugc.awemepushapi.DefaultHubbleIHubblePushGuideServiceImpl;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS877S0100000_46;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;

/* loaded from: classes42.dex */
public final class LikePresenter extends AbstractC2204171B8i {
    public final Lazy a = LazyKt__LazyJVMKt.lazy(new ALambdaS877S0100000_46(this, 192));
    public int b;
    public long c;
    public boolean d;

    public final void LIZIZ() {
        int userDigg;
        long diggCount;
        if (getAweme() == null) {
            return;
        }
        Aweme aweme = getAweme();
        boolean z = false;
        if (aweme != null) {
            userDigg = aweme.getUserDigg();
        } else {
            userDigg = 0;
        }
        this.b = userDigg;
        Aweme aweme2 = getAweme();
        Intrinsics.checkNotNull(aweme2);
        if (C2204521B9r.LJ(aweme2)) {
            Room roomLIZ = AwemeUtilsKt.LIZ(aweme2);
            if (roomLIZ != null) {
                diggCount = roomLIZ.diggCount;
            } else {
                diggCount = -1;
            }
        } else {
            AwemeStatistics statistics = aweme2.getStatistics();
            if (statistics != null) {
                diggCount = statistics.getDiggCount();
            } else {
                diggCount = 0;
            }
        }
        this.c = diggCount;
        if (this.b == 1) {
            z = true;
        }
        LIZLLL(z);
    }

    public final void LIZLLL(boolean z) {
        this.d = z;
        AppCompatImageView appCompatImageView = (AppCompatImageView) findViewById(R.id.ory);
        TextView textView = (TextView) findViewById(R.id.oa__res_0x7f0a5ff4);
        boolean z2 = false;
        if (z) {
            if (appCompatImageView != null) {
                appCompatImageView.setImageResource(R.drawable.__res_0x7f081eab);
                DrawableCompat.setTint(appCompatImageView.getDrawable(), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(appCompatImageView.getContext(), R.color.__res_0x7f060156));
            }
            long j = this.c;
            if (this.b == 0) {
                z2 = true;
            }
            Lazy lazy = UtilsKt.LIZ;
            if (z2) {
                j++;
            }
            if (textView != null) {
                textView.setText(StringsKt__StringsJVMKt.replace$default(C2204371B9c.LIZ(j, "赞"), "w", "万", false, 4, (Object) null));
                return;
            }
            return;
        }
        if (appCompatImageView != null) {
            appCompatImageView.setImageResource(R.drawable.__res_0x7f081eac);
            DrawableCompat.setTint(appCompatImageView.getDrawable(), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(appCompatImageView.getContext(), R.color.__res_0x7f060631));
        }
        long j2 = this.c;
        if (this.b == 1) {
            z2 = true;
        }
        Lazy lazy2 = UtilsKt.LIZ;
        if (z2) {
            j2--;
        }
        if (textView == null) {
            return;
        }
        textView.setText(StringsKt__StringsJVMKt.replace$default(C2204371B9c.LIZ(j2, "赞"), "w", "万", false, 4, (Object) null));
    }

    @Override // X.AbstractC2204171B8i
    public final void onBindData(Aweme aweme) {
        View viewFindViewById;
        String strReplace$default;
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        super.onBindData(aweme);
        AppCompatTextView appCompatTextView = (AppCompatTextView) findViewById(R.id.oa__res_0x7f0a5ff4);
        if (appCompatTextView != null) {
            long diggCount = -1;
            if (C2204521B9r.LJ(aweme)) {
                Room roomLIZ = AwemeUtilsKt.LIZ(aweme);
                if (roomLIZ != null) {
                    diggCount = roomLIZ.diggCount;
                }
                strReplace$default = StringsKt__StringsJVMKt.replace$default(C2204371B9c.LIZ(diggCount, "喜欢"), "w", "万", false, 4, (Object) null);
            } else {
                AwemeStatistics statistics = aweme.getStatistics();
                if (statistics != null) {
                    diggCount = statistics.getDiggCount();
                }
                strReplace$default = StringsKt__StringsJVMKt.replace$default(C2204371B9c.LIZ(diggCount, "喜欢"), "w", "万", false, 4, (Object) null);
            }
            appCompatTextView.setText(strReplace$default);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("点赞数");
            sb.append((Object) appCompatTextView.getText());
            appCompatTextView.setContentDescription(StringBuilderCache.release(sb));
        }
        AppCompatImageView appCompatImageView = (AppCompatImageView) findViewById(R.id.ory);
        if (appCompatImageView != null) {
            if (aweme.isLike()) {
                appCompatImageView.setImageResource(R.drawable.__res_0x7f081eab);
                DrawableCompat.setTint(appCompatImageView.getDrawable(), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(appCompatImageView.getResources(), R.color.__res_0x7f060156));
            } else {
                appCompatImageView.setImageResource(R.drawable.__res_0x7f081eac);
                DrawableCompat.setTint(appCompatImageView.getDrawable(), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(appCompatImageView.getContext(), R.color.__res_0x7f060631));
            }
        }
        LIZIZ();
        if (getCardContext().LJ().LJI.LIZ && (viewFindViewById = findViewById(R.id.oru)) != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewFindViewById, new ACListenerS4S0300000_2(viewFindViewById, this, aweme, 43));
        }
    }

    public final void LIZ(final Aweme aweme) {
        boolean z;
        if (!NetworkUtils.isNetworkAvailable(UGFileUtilsKt.getContext())) {
            DmtToast.makeNeutralToast(UGFileUtilsKt.getContext(), R.string.network_unavailable).show();
            return;
        }
        final String str = "click_like";
        final AccountProxyService.OnLoginCallback onLoginCallback = new AccountProxyService.OnLoginCallback() { // from class: X.05OP
            @Override // com.ss.android.ugc.aweme.account.AccountProxyService.OnLoginCallback
            public final /* synthetic */ void onResultCancelled(Bundle bundle) {
                AccountProxyService.OnLoginCallback.CC.$default$onResultCancelled(this, bundle);
            }

            @Override // com.ss.android.ugc.aweme.account.AccountProxyService.OnLoginCallback
            public final void onResultOK() {
                this.a.LIZ(aweme);
            }
        };
        final Context context = getPageContext().getContext();
        if (context == null) {
            View rootView = getRootView();
            if (rootView != null) {
                context = rootView.getContext();
            } else {
                context = null;
            }
        }
        Function0<Unit> function0 = new Function0<Unit>() { // from class: com.ss.android.ugc.aweme.c2page.impl.newarchitecture.card.base.interactive.like.LikePresenter$checkIsLogin$action$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Unit invoke() {
                String aid;
                Context context2 = context;
                String value = this.getPageContext().getScene().getValue();
                String str2 = str;
                C0VSS c0vss = new C0VSS();
                Aweme aweme2 = aweme;
                if (aweme2 != null) {
                    aid = aweme2.getAid();
                } else {
                    aid = null;
                }
                c0vss.LIZ.putString("group_id", aid);
                AccountProxyService.showLogin(context2, value, str2, c0vss.LIZ, onLoginCallback);
                return Unit.INSTANCE;
            }
        };
        boolean z2 = true;
        if (Intrinsics.areEqual("click_like", "click_like")) {
            if (DiggNotCheckLoginExperiment.LJFF()) {
                function0.invoke();
                return;
            }
        } else if (!AccountProxyService.userService().isLogin()) {
            function0.invoke();
            return;
        }
        if (aweme.getUserDigg() == 0) {
            z = true;
        } else {
            z = false;
        }
        if (!this.d) {
            if (z) {
                if (aweme.isCanPlay() && !aweme.isDelete()) {
                    if (PrivacyPermissionService.LIZIZ.LIZ(aweme)) {
                        DmtToast.makeNeutralToast(UGFileUtilsKt.getContext(), R.string.__res_0x7f116c94).show();
                        return;
                    }
                    DefaultHubbleIHubblePushGuideServiceImpl.LIZJ().LIZ();
                    LIZLLL(true);
                    final C1BC6 c1bc6 = new C1BC6(getPageContext().getScene().getValue(), aweme, 1);
                    EventBusWrapper.post(new Object(aweme, c1bc6) { // from class: X.1B9e
                        {
                            Intrinsics.checkNotNullParameter(aweme, "aweme");
                            Intrinsics.checkNotNullParameter(c1bc6, "c2diggParams");
                        }
                    });
                    DislikeVM dislikeVM = (DislikeVM) this.a.getValue();
                    if (dislikeVM != null) {
                        dislikeVM.Zk1(C1BBR.LJ(this), new C1BC6(getPageContext().getScene().getValue(), aweme, 1));
                        return;
                    }
                    return;
                }
                DmtToast.makeNeutralToast(UGFileUtilsKt.getContext(), R.string.__res_0x7f113023).show();
                return;
            }
        } else if (!z) {
            LIZLLL(false);
            final C1BC6 c1bc62 = new C1BC6(getPageContext().getScene().getValue(), aweme, 0);
            EventBusWrapper.post(new Object(aweme, c1bc62) { // from class: X.1B9e
                {
                    Intrinsics.checkNotNullParameter(aweme, "aweme");
                    Intrinsics.checkNotNullParameter(c1bc62, "c2diggParams");
                }
            });
            DislikeVM dislikeVM2 = (DislikeVM) this.a.getValue();
            if (dislikeVM2 != null) {
                dislikeVM2.Zk1(C1BBR.LJ(this), new C1BC6(getPageContext().getScene().getValue(), aweme, 0));
                return;
            }
            return;
        }
        if (aweme.getUserDigg() != 1) {
            z2 = false;
        }
        this.d = z2;
        LIZLLL(z2);
    }
}
