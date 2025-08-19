package com.ss.android.ugc.aweme.ml.video.channel.newarch.card.common.digg;

import X.AbstractC1074370dxI;
import X.AbstractC2204171B8i;
import X.C0W3M;
import X.C0W3N;
import X.C1074380dxJ;
import X.C1695730u7U;
import X.C1HGI;
import X.C21629419e5;
import Y.ACListenerS6S0300000_4;
import android.content.Context;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.core.util.Pair;
import com.GlobalProxyLancet;
import com.bytedance.android.ug.UGFileUtilsKt;
import com.bytedance.dux.tools.ViewExtensionsKt;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeStatistics;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS864S0100000_33;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes36.dex */
public final class DiggClickPresenter extends AbstractC2204171B8i implements C0W3M {
    public long a;
    public C0W3N b;
    public AbstractC1074370dxI c;
    public final Lazy d = LazyKt__LazyJVMKt.lazy(new ALambdaS864S0100000_33(this, 652));
    public final Lazy e = LazyKt__LazyJVMKt.lazy(new ALambdaS864S0100000_33(this, 651));

    public final ImageView LIZ() {
        return (ImageView) this.d.getValue();
    }

    @Override // X.AbstractC2204171B8i
    public final void onViewRecycled() {
        super.onViewRecycled();
        C0W3N c0w3n = this.b;
        if (c0w3n != null) {
            c0w3n.unBindModel();
        }
        C0W3N c0w3n2 = this.b;
        if (c0w3n2 != null) {
            c0w3n2.unBindView();
        }
        if (EventBusWrapper.isRegistered(this)) {
            EventBusWrapper.unregister(this);
        }
    }

    @Override // X.AbstractC2204171B8i
    public final void onCardViewCreated(View itemView) {
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        super.onCardViewCreated(itemView);
        this.b = new C0W3N();
        this.c = new C1074380dxJ();
    }

    @Override // X.C0W3M
    public final void onItemDiggFailed(Exception exc) {
        boolean zIsSelected;
        ImageView imageViewLIZ = LIZ();
        if (imageViewLIZ != null) {
            zIsSelected = imageViewLIZ.isSelected();
        } else {
            zIsSelected = false;
        }
        ImageView imageViewLIZ2 = LIZ();
        if (imageViewLIZ2 != null) {
            imageViewLIZ2.setSelected(!zIsSelected);
        }
        if (zIsSelected) {
            long j = this.a - 1;
            this.a = j;
            LIZLLL(j);
        } else {
            long j2 = this.a + 1;
            this.a = j2;
            LIZLLL(j2);
        }
    }

    @Override // X.C0W3M
    public final void onItemDiggSuccess(Pair<String, Integer> pair) {
        String aid;
        int iIntValue;
        Integer num;
        Aweme aweme = getAweme();
        if (aweme != null) {
            if (pair != null && (num = pair.second) != null) {
                iIntValue = num.intValue();
            } else {
                iIntValue = 0;
            }
            aweme.setUserDigg(iIntValue);
        }
        Aweme aweme2 = getAweme();
        if (aweme2 != null) {
            aid = aweme2.getAid();
        } else {
            aid = null;
        }
        EventBusWrapper.post(new C21629419e5(13, aid));
    }

    public final void LIZLLL(long j) {
        int i;
        String strLIZIZ;
        TextView textView = (TextView) this.e.getValue();
        CharSequence text = null;
        if (textView != null) {
            if (j <= 0) {
                strLIZIZ = "赞";
            } else {
                strLIZIZ = C1HGI.LIZIZ(j);
                Intrinsics.checkNotNullExpressionValue(strLIZIZ, "getDisplayCount2(...)");
            }
            textView.setText(strLIZIZ);
        }
        View rootView = getRootView();
        if (rootView != null) {
            Context context = UGFileUtilsKt.getContext();
            ImageView imageViewLIZ = LIZ();
            if (imageViewLIZ != null && imageViewLIZ.isSelected()) {
                i = R.string.__res_0x7f115da9;
            } else {
                i = R.string.__res_0x7f115daa;
            }
            Object[] objArr = new Object[1];
            TextView textView2 = (TextView) this.e.getValue();
            if (textView2 != null) {
                text = textView2.getText();
            }
            objArr[0] = text;
            rootView.setContentDescription(context.getString(i, objArr));
        }
    }

    @Override // X.AbstractC2204171B8i
    public final void onBindData(Aweme aweme) {
        long diggCount;
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        super.onBindData(aweme);
        if (!EventBusWrapper.isRegistered(this)) {
            EventBusWrapper.register(this);
        }
        C0W3N c0w3n = this.b;
        if (c0w3n != null) {
            c0w3n.bindModel(this.c);
        }
        C0W3N c0w3n2 = this.b;
        if (c0w3n2 != null) {
            c0w3n2.LJJ(this);
        }
        View rootView = getRootView();
        if (rootView != null) {
            ViewExtensionsKt.LJIIIIZZ(rootView);
        }
        ImageView imageViewLIZ = LIZ();
        if (imageViewLIZ != null) {
            boolean z = true;
            if (!aweme.isLike()) {
                z = false;
            }
            imageViewLIZ.setSelected(z);
        }
        AwemeStatistics statistics = aweme.getStatistics();
        if (statistics != null) {
            diggCount = statistics.getDiggCount();
        } else {
            diggCount = 0;
        }
        this.a = diggCount;
        LIZLLL(diggCount);
        if (!C1695730u7U.LIZLLL(aweme)) {
            View rootView2 = getRootView();
            if (rootView2 != null) {
                ViewExtensionsKt.makeGone(rootView2);
            }
        } else {
            View rootView3 = getRootView();
            if (rootView3 != null) {
                ViewExtensionsKt.LJIIIIZZ(rootView3);
            }
        }
        View rootView4 = getRootView();
        if (rootView4 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(rootView4, new ACListenerS6S0300000_4(rootView4, aweme, this, 59));
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:27:0x0057  */
    @org.greenrobot.eventbus.Subscribe
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onVideoEvent(X.C21629419e5 r4) {
        /*
            r3 = this;
            java.lang.String r0 = "event"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r4, r0)
            int r1 = r4.LIZ
            r0 = 13
            if (r1 != r0) goto L49
            android.widget.ImageView r2 = r3.LIZ()
            if (r2 == 0) goto L21
            com.ss.android.ugc.aweme.feed.model.Aweme r0 = r3.getAweme()
            if (r0 == 0) goto L57
            int r1 = r0.getUserDigg()
            r0 = 1
            if (r1 != r0) goto L57
        L1e:
            r2.setSelected(r0)
        L21:
            com.ss.android.ugc.aweme.feed.model.Aweme r0 = r3.getAweme()
            if (r0 == 0) goto L54
            com.ss.android.ugc.aweme.feed.model.AwemeStatistics r0 = r0.getStatistics()
            if (r0 == 0) goto L54
            long r0 = r0.getDiggCount()
        L31:
            r3.a = r0
            r3.LIZLLL(r0)
            com.ss.android.ugc.aweme.feed.model.Aweme r0 = r3.getAweme()
            boolean r0 = X.C1695730u7U.LIZLLL(r0)
            if (r0 != 0) goto L4a
            android.view.View r0 = r3.getRootView()
            if (r0 == 0) goto L49
            com.bytedance.dux.tools.ViewExtensionsKt.makeGone(r0)
        L49:
            return
        L4a:
            android.view.View r0 = r3.getRootView()
            if (r0 == 0) goto L49
            com.bytedance.dux.tools.ViewExtensionsKt.LJIIIIZZ(r0)
            return
        L54:
            r0 = 0
            goto L31
        L57:
            r0 = 0
            goto L1e
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.ml.video.channel.newarch.card.common.digg.DiggClickPresenter.onVideoEvent(X.19e5):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:25:0x0061  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x006d  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x0075  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x0095  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x00c8  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x00d0  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x00e8  */
    /* JADX WARN: Removed duplicated region for block: B:62:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZIZ(final com.ss.android.ugc.aweme.feed.model.Aweme r19) {
        /*
            Method dump skipped, instructions count: 257
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.ml.video.channel.newarch.card.common.digg.DiggClickPresenter.LIZIZ(com.ss.android.ugc.aweme.feed.model.Aweme):void");
    }
}
