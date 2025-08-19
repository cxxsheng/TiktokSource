package com.ss.android.ugc.aweme.search.ai.specificbiz.bizmodule.content.presenter;

import X.C0K25;
import X.C0LNP;
import X.C0Z9U;
import X.C0ZHL;
import X.C1016103rQ;
import X.C1068390dne;
import X.C1068530dns;
import X.C1068580dnx;
import X.C1068590dny;
import X.C1072130dtg;
import X.C21629419e5;
import X.InterfaceC1068720doB;
import X.InterfaceC2238708j8;
import Y.ACListenerS37S0200000_24;
import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.widget.LinearLayout;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.GlobalProxyLancet;
import com.bytedance.dux.text.DuxTextView;
import com.bytedance.ies.ugc.aweme.category.utils.CommonUtilsKt;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeStatistics;
import com.ss.android.ugc.aweme.feed.presenter.ItemDeletePresenter;
import com.ss.android.ugc.aweme.im.service.model.IMFakeWriteAwemeShareCountEvent;
import kotlin.jvm.internal.ALambdaS855S0100000_24;
import kotlin.jvm.internal.ALambdaS908S0100000_24;
import kotlin.jvm.internal.Intrinsics;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;

/* loaded from: classes18.dex */
public final class AiOriginalSharePresenter implements C0Z9U, InterfaceC2238708j8<C21629419e5>, InterfaceC1068720doB {
    public final String a;
    public ItemDeletePresenter b;
    public long c;
    public LinearLayout d;
    public DuxTextView e;
    public ConstraintLayout f;
    public Aweme g;
    public C0ZHL h;
    public C1068390dne i;
    public C1068530dns j;

    @Override // X.InterfaceC2238708j8
    public void onInternalEvent(C21629419e5 c21629419e5) {
    }

    @Override // X.InterfaceC1068720doB
    public final void onItemDeleteFailed(Exception exc, C0LNP c0lnp) {
    }

    @Override // X.InterfaceC1068720doB
    public final void onItemDeleteSuccess(String str, C0LNP c0lnp) {
    }

    public AiOriginalSharePresenter(String enterFrom) {
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        this.a = enterFrom;
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public final void onEvent(IMFakeWriteAwemeShareCountEvent iMFakeWriteAwemeShareCountEvent) {
        Long shareCount;
        Aweme aweme = null;
        if (iMFakeWriteAwemeShareCountEvent != null && iMFakeWriteAwemeShareCountEvent.getAid() != null) {
            String aid = iMFakeWriteAwemeShareCountEvent.getAid();
            Aweme aweme2 = this.g;
            if (aweme2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mAweme");
                aweme2 = null;
            }
            if (TextUtils.equals(aid, aweme2.getAid()) && (shareCount = iMFakeWriteAwemeShareCountEvent.getShareCount()) != null) {
                long jLongValue = shareCount.longValue() + iMFakeWriteAwemeShareCountEvent.getAddCount();
                Aweme aweme3 = this.g;
                if (aweme3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mAweme");
                } else {
                    aweme = aweme3;
                }
                AwemeStatistics statistics = aweme.getStatistics();
                if (statistics != null) {
                    statistics.setShareCount(jLongValue);
                }
                LIZIZ(0);
            }
        }
    }

    public final void LIZIZ(Integer num) {
        boolean z;
        Long lValueOf;
        long shareCount;
        int iIntValue;
        Aweme aweme = this.g;
        DuxTextView duxTextView = null;
        if (aweme == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mAweme");
            aweme = null;
        }
        AwemeStatistics statistics = aweme.getStatistics();
        if (statistics != null && this.c == statistics.getShareCount()) {
            z = true;
        } else {
            z = false;
        }
        long shareCount2 = 0;
        if (z) {
            Aweme aweme2 = this.g;
            if (aweme2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mAweme");
                aweme2 = null;
            }
            AwemeStatistics statistics2 = aweme2.getStatistics();
            if (statistics2 != null) {
                shareCount = statistics2.getShareCount();
            } else {
                shareCount = 0;
            }
            if (num != null) {
                iIntValue = num.intValue();
            } else {
                iIntValue = 0;
            }
            long j = shareCount + iIntValue;
            Aweme aweme3 = this.g;
            if (aweme3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mAweme");
                aweme3 = null;
            }
            AwemeStatistics statistics3 = aweme3.getStatistics();
            if (statistics3 != null) {
                statistics3.setShareCount(j);
            }
        }
        DuxTextView duxTextView2 = this.e;
        if (duxTextView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("shareTv");
            duxTextView2 = null;
        }
        Aweme aweme4 = this.g;
        if (aweme4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mAweme");
            aweme4 = null;
        }
        AwemeStatistics statistics4 = aweme4.getStatistics();
        if (statistics4 != null) {
            lValueOf = Long.valueOf(statistics4.getShareCount());
        } else {
            lValueOf = null;
        }
        duxTextView2.setText(CommonUtilsKt.LJFF(lValueOf, new ALambdaS855S0100000_24(this, 699)));
        Aweme aweme5 = this.g;
        if (aweme5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mAweme");
            aweme5 = null;
        }
        AwemeStatistics statistics5 = aweme5.getStatistics();
        if (statistics5 != null) {
            shareCount2 = statistics5.getShareCount();
        }
        this.c = shareCount2;
        LinearLayout linearLayout = this.d;
        if (linearLayout == null) {
            Intrinsics.throwUninitializedPropertyAccessException("shareContainer");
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
            Intrinsics.throwUninitializedPropertyAccessException("shareTv");
        } else {
            duxTextView = duxTextView3;
        }
        objArr[0] = duxTextView.getText();
        linearLayout.setContentDescription(context.getString(R.string.__res_0x7f117819, objArr));
    }

    @Override // X.C0Z9U
    public final void LIZ(C0ZHL context, Aweme aweme, ConstraintLayout constraintLayout) {
        long shareCount;
        Intrinsics.checkNotNullParameter(context, "context");
        C0ZHL c0zhl = null;
        if ((constraintLayout instanceof ConstraintLayout) && constraintLayout != null) {
            this.f = constraintLayout;
            if (constraintLayout == null) {
                Intrinsics.throwUninitializedPropertyAccessException("root");
                constraintLayout = null;
            }
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(constraintLayout, R.id.prq);
            LinearLayout linearLayout = (LinearLayout) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
            Intrinsics.checkNotNull(linearLayout);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(linearLayout, new ACListenerS37S0200000_24(this, linearLayout, 85));
            Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "apply(...)");
            this.d = linearLayout;
            ConstraintLayout constraintLayout2 = this.f;
            if (constraintLayout2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("root");
                constraintLayout2 = null;
            }
            Intrinsics.checkNotNullExpressionValue(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(constraintLayout2, R.id.kcj), "findViewById(...)");
            ConstraintLayout constraintLayout3 = this.f;
            if (constraintLayout3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("root");
                constraintLayout3 = null;
            }
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(constraintLayout3, R.id._2_6_res_0x7f0abde6);
            Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
            this.e = (DuxTextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
            ItemDeletePresenter itemDeletePresenter = new ItemDeletePresenter();
            this.b = itemDeletePresenter;
            itemDeletePresenter.bindModel(new C1068580dnx());
            ItemDeletePresenter itemDeletePresenter2 = this.b;
            if (itemDeletePresenter2 != null) {
                itemDeletePresenter2.LJJ(this);
            }
            if (aweme == null) {
                return;
            }
            this.g = aweme;
            C1068390dne c1068390dneLIZ = C1016103rQ.LIZ(context.LIZJ);
            if (c1068390dneLIZ == null) {
                return;
            }
            this.i = c1068390dneLIZ;
            C1068530dns c1068530dnsLIZ = C1068590dny.LIZ(context.LIZJ);
            if (c1068530dnsLIZ == null) {
                return;
            }
            this.j = c1068530dnsLIZ;
            this.h = context;
            Aweme aweme2 = this.g;
            if (aweme2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mAweme");
                aweme2 = null;
            }
            AwemeStatistics statistics = aweme2.getStatistics();
            if (statistics != null) {
                shareCount = statistics.getShareCount();
            } else {
                shareCount = 0;
            }
            this.c = shareCount;
            LIZIZ(0);
            C1068390dne c1068390dne = this.i;
            if (c1068390dne == null) {
                Intrinsics.throwUninitializedPropertyAccessException("basicVM");
                c1068390dne = null;
            }
            C1072130dtg<Integer> c1072130dtg = c1068390dne.d;
            C0ZHL c0zhl2 = this.h;
            if (c0zhl2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("moduleContext");
            } else {
                c0zhl = c0zhl2;
            }
            c1072130dtg.LIZLLL(c0zhl.LIZJ, new C0K25(new ALambdaS908S0100000_24(this, 614)));
        }
    }
}
