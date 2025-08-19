package com.ss.android.ugc.aweme.search.ai.specificbiz.bizmodule.content.presenter;

import X.C0Z9U;
import X.C0ZHL;
import X.C1016103rQ;
import X.C1068530dns;
import X.C1068590dny;
import X.C1075130dyW;
import X.C1075160dyZ;
import X.C1190750gz0;
import X.C21629419e5;
import X.C2401111IsM;
import Y.ACListenerS16S0200000_2;
import android.content.Context;
import android.os.Bundle;
import android.view.View;
import android.widget.LinearLayout;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.GlobalProxyLancet;
import com.bytedance.dux.image.DuxImageView;
import com.bytedance.dux.text.DuxTextView;
import com.bytedance.ies.ugc.aweme.category.utils.CommonUtilsKt;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeStatistics;
import com.ss.android.ugc.aweme.feed.play.EventTrackingUtils;
import com.ss.android.ugc.aweme.feed.utils.INearbyVideoMobHelper;
import com.ss.android.ugc.aweme.metrics.LikeVideoEvent;
import com.ss.android.ugc.aweme.privacy.service.PrivacyPermissionService;
import com.ss.android.ugc.aweme.search.ai.specificbiz.bizmodule.content.presenter.AiOriginalDiggPresenter;
import com.ss.android.ugc.aweme.search.ai.specificbiz.bizmodule.content.repository.AiOriginalBottomBarActRepository;
import io.reactivex.disposables.Disposable;
import kotlin.jvm.internal.ALambdaS126S0101000_24;
import kotlin.jvm.internal.ALambdaS855S0100000_24;
import kotlin.jvm.internal.ALambdaS908S0100000_24;
import kotlin.jvm.internal.ALambdaS961S0100000_24;
import kotlin.jvm.internal.Intrinsics;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;

/* loaded from: classes18.dex */
public final class AiOriginalDiggPresenter implements C0Z9U, Disposable {
    public final /* synthetic */ C1075160dyZ a;
    public final String b;
    public LinearLayout c;
    public DuxImageView d;
    public DuxTextView e;
    public ConstraintLayout f;
    public Aweme g;
    public C0ZHL h;
    public C1068530dns i;
    public boolean j;
    public int k;
    public long l;

    /* renamed from: m, reason: collision with root package name */
    public boolean f12018m;

    @Override // io.reactivex.disposables.Disposable
    public final void dispose() {
        this.a.dispose();
    }

    @Override // io.reactivex.disposables.Disposable
    public final boolean isDisposed() {
        return this.a.isDisposed();
    }

    public final void LJ() {
        long diggCount;
        Aweme aweme = this.g;
        Aweme aweme2 = null;
        if (aweme == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mAweme");
            aweme = null;
        }
        this.k = aweme.getUserDigg();
        Aweme aweme3 = this.g;
        if (aweme3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mAweme");
        } else {
            aweme2 = aweme3;
        }
        AwemeStatistics statistics = aweme2.getStatistics();
        if (statistics != null) {
            diggCount = statistics.getDiggCount();
        } else {
            diggCount = 0;
        }
        this.l = diggCount;
        boolean z = true;
        if (this.k != 1) {
            z = false;
        }
        LIZLLL(z);
    }

    public AiOriginalDiggPresenter(String enterFrom) {
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        this.a = new C1075160dyZ();
        this.b = enterFrom;
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public final void onVideoEvent(C21629419e5 event) {
        String str;
        Intrinsics.checkNotNullParameter(event, "event");
        if (event.LIZ != 13) {
            return;
        }
        Object obj = event.LIZIZ;
        Aweme aweme = null;
        if ((obj instanceof String) && (str = (String) obj) != null && str.length() != 0) {
            Aweme aweme2 = this.g;
            if (aweme2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mAweme");
            } else {
                aweme = aweme2;
            }
            if (Intrinsics.areEqual(str, aweme.getAid())) {
                LJ();
            }
        }
    }

    public final void LIZLLL(boolean z) {
        long j;
        boolean z2;
        int i;
        boolean z3;
        this.f12018m = z;
        DuxImageView duxImageView = this.d;
        DuxTextView duxTextView = null;
        if (duxImageView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("diggIv");
            duxImageView = null;
        }
        duxImageView.setSelected(z);
        if (z) {
            j = this.l;
            if (this.k == 0) {
                z3 = true;
            } else {
                z3 = false;
            }
            if (z3) {
                j++;
            }
        } else {
            j = this.l;
            if (this.k == 1) {
                z2 = true;
            } else {
                z2 = false;
            }
            if (z2) {
                j--;
            }
        }
        DuxTextView duxTextView2 = this.e;
        if (duxTextView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("diggTv");
            duxTextView2 = null;
        }
        duxTextView2.setText(CommonUtilsKt.LJFF(Long.valueOf(j), new ALambdaS855S0100000_24(this, 698)));
        if (this.f12018m) {
            i = R.string.__res_0x7f117815;
        } else {
            i = R.string.__res_0x7f11781b;
        }
        LinearLayout linearLayout = this.c;
        if (linearLayout == null) {
            Intrinsics.throwUninitializedPropertyAccessException("diggContainer");
            linearLayout = null;
        }
        C0ZHL c0zhl = this.h;
        if (c0zhl == null) {
            Intrinsics.throwUninitializedPropertyAccessException("moduleContext");
            c0zhl = null;
        }
        Context context = c0zhl.LIZ;
        Object[] objArr = new Object[1];
        DuxTextView duxTextView3 = this.e;
        if (duxTextView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("diggTv");
        } else {
            duxTextView = duxTextView3;
        }
        objArr[0] = duxTextView.getText();
        linearLayout.setContentDescription(context.getString(i, objArr));
    }

    public final void LIZJ(final boolean z, final boolean z2) {
        if (this.j) {
            return;
        }
        Aweme aweme = this.g;
        C0ZHL c0zhl = null;
        if (aweme == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mAweme");
            aweme = null;
        }
        C0ZHL c0zhl2 = this.h;
        if (c0zhl2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("moduleContext");
        } else {
            c0zhl = c0zhl2;
        }
        C1190750gz0.LIZIZ("click_like", aweme, c0zhl.LIZ, new AccountProxyService.OnLoginCallback() { // from class: X.0dyV
            @Override // com.ss.android.ugc.aweme.account.AccountProxyService.OnLoginCallback
            public final /* synthetic */ void onResultCancelled(Bundle bundle) {
                AccountProxyService.OnLoginCallback.CC.$default$onResultCancelled(this, bundle);
            }

            @Override // com.ss.android.ugc.aweme.account.AccountProxyService.OnLoginCallback
            public final void onResultOK() {
                boolean z3;
                AiOriginalDiggPresenter aiOriginalDiggPresenter = this.a;
                boolean z4 = z;
                boolean z5 = z2;
                Aweme aweme2 = aiOriginalDiggPresenter.g;
                Aweme aweme3 = null;
                if (aweme2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mAweme");
                    aweme2 = null;
                }
                boolean z6 = true;
                if (aweme2.getUserDigg() == 0) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                boolean z7 = aiOriginalDiggPresenter.f12018m;
                if (!z7 && z3) {
                    Aweme aweme4 = aiOriginalDiggPresenter.g;
                    if (aweme4 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("mAweme");
                        aweme4 = null;
                    }
                    if (aweme4.isCanPlay()) {
                        Aweme aweme5 = aiOriginalDiggPresenter.g;
                        if (aweme5 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("mAweme");
                            aweme5 = null;
                        }
                        if (!aweme5.isDelete()) {
                            PrivacyPermissionService privacyPermissionService = PrivacyPermissionService.LIZIZ;
                            Aweme aweme6 = aiOriginalDiggPresenter.g;
                            if (aweme6 == null) {
                                Intrinsics.throwUninitializedPropertyAccessException("mAweme");
                            } else {
                                aweme3 = aweme6;
                            }
                            if (!privacyPermissionService.LIZ(aweme3)) {
                                aiOriginalDiggPresenter.LIZLLL(true);
                                aiOriginalDiggPresenter.LIZIZ(1, z4);
                                return;
                            }
                            return;
                        }
                        return;
                    }
                    return;
                }
                if (!z5 && z7 && !z3) {
                    aiOriginalDiggPresenter.LIZLLL(false);
                    aiOriginalDiggPresenter.LIZIZ(0, false);
                    return;
                }
                Aweme aweme7 = aiOriginalDiggPresenter.g;
                if (aweme7 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mAweme");
                } else {
                    aweme3 = aweme7;
                }
                if (aweme3.getUserDigg() != 1) {
                    z6 = false;
                }
                aiOriginalDiggPresenter.f12018m = z6;
                aiOriginalDiggPresenter.LIZLLL(z6);
            }
        });
    }

    public final void LIZIZ(int i, boolean z) {
        String str;
        String str2;
        this.j = true;
        C0ZHL c0zhl = this.h;
        C1068530dns c1068530dns = null;
        if (c0zhl == null) {
            Intrinsics.throwUninitializedPropertyAccessException("moduleContext");
            c0zhl = null;
        }
        Context context = c0zhl.LIZ;
        Aweme aweme = this.g;
        if (aweme == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mAweme");
            aweme = null;
        }
        Disposable disposableLIZ = AiOriginalBottomBarActRepository.Companion.LIZ(context, new C1075130dyW(aweme, i), new ALambdaS126S0101000_24(this, i, 15), new ALambdaS908S0100000_24(this, 613));
        Intrinsics.checkNotNullParameter(disposableLIZ, "<this>");
        C1075160dyZ c1075160dyZ = this.a;
        c1075160dyZ.getClass();
        c1075160dyZ.LIZ(disposableLIZ);
        if (i == 1) {
            str = "like";
        } else {
            str = "like_cancel";
        }
        LikeVideoEvent likeVideoEvent = new LikeVideoEvent(str);
        Aweme aweme2 = this.g;
        if (aweme2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mAweme");
            aweme2 = null;
        }
        likeVideoEvent.LJJJJIZL(aweme2);
        likeVideoEvent.LIZJ = this.b;
        likeVideoEvent.LJJJZ = "ai_chat_original_page";
        String str3 = "click_double_like";
        if (z) {
            str2 = "click_double_like";
        } else {
            str2 = "click_like";
        }
        likeVideoEvent.LJJLIIIJ = str2;
        INearbyVideoMobHelper iNearbyVideoMobHelperLJIJJLI = C2401111IsM.LIZIZ.LJIJJLI();
        Aweme aweme3 = this.g;
        if (aweme3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mAweme");
            aweme3 = null;
        }
        iNearbyVideoMobHelperLJIJJLI.LIZIZ(aweme3, "ai_original_page", str, new ALambdaS961S0100000_24(likeVideoEvent, 68));
        LinearLayout linearLayout = this.c;
        if (linearLayout == null) {
            Intrinsics.throwUninitializedPropertyAccessException("diggContainer");
            linearLayout = null;
        }
        EventTrackingUtils.mergeBtmReportParams(likeVideoEvent, "a1128.b876950", linearLayout);
        likeVideoEvent.post();
        if (!z) {
            if (i == 1) {
                str3 = "click_single_like";
            } else {
                str3 = "click_cancel_like";
            }
        }
        C1068530dns c1068530dns2 = this.i;
        if (c1068530dns2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("bottomBarVm");
        } else {
            c1068530dns = c1068530dns2;
        }
        c1068530dns.getClass();
        c1068530dns.a.setValue(str3);
    }

    @Override // X.C0Z9U
    public final void LIZ(C0ZHL context, Aweme aweme, ConstraintLayout constraintLayout) {
        Intrinsics.checkNotNullParameter(context, "context");
        ConstraintLayout constraintLayout2 = null;
        if ((constraintLayout instanceof ConstraintLayout) && constraintLayout != null) {
            this.f = constraintLayout;
            if (constraintLayout == null) {
                Intrinsics.throwUninitializedPropertyAccessException("root");
                constraintLayout = null;
            }
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(constraintLayout, R.id.pgt);
            LinearLayout linearLayout = (LinearLayout) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
            Intrinsics.checkNotNull(linearLayout);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(linearLayout, new ACListenerS16S0200000_2(linearLayout, this, 925));
            Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "apply(...)");
            this.c = linearLayout;
            ConstraintLayout constraintLayout3 = this.f;
            if (constraintLayout3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("root");
                constraintLayout3 = null;
            }
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(constraintLayout3, R.id.m8i);
            Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
            this.d = (DuxImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
            ConstraintLayout constraintLayout4 = this.f;
            if (constraintLayout4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("root");
            } else {
                constraintLayout2 = constraintLayout4;
            }
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(constraintLayout2, R.id._2ks_res_0x7f0ab9be);
            Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, "findViewById(...)");
            this.e = (DuxTextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3;
            if (aweme == null) {
                return;
            }
            this.g = aweme;
            C1068530dns c1068530dnsLIZ = C1068590dny.LIZ(context.LIZJ);
            if (c1068530dnsLIZ == null) {
                return;
            }
            this.i = c1068530dnsLIZ;
            if (C1016103rQ.LIZ(context.LIZJ) == null) {
                return;
            }
            this.h = context;
            LJ();
        }
    }
}
