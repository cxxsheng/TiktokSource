package com.ss.android.ugc.aweme.pinch.inner.presenter;

import X.AbstractC1072510duI;
import X.C1655760t51;
import X.C1658270t94;
import X.C1658410t9I;
import X.C1671070tTi;
import X.C23646098f;
import X.C841580Wt7;
import X.InterfaceC1659530tB6;
import Y.AConsumerS120S0100000_33;
import android.text.TextUtils;
import android.util.TypedValue;
import android.view.View;
import com.GlobalProxyLancet;
import com.bytedance.dux.text.DuxTextView;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayerContext;
import com.ss.android.ugc.aweme.feed.subtitle.SubtitleAndTranslationApi;
import com.ss.ugc.aweme.ClaInfo;
import com.ss.ugc.aweme.OriginalLanguageInfo;
import com.ss.ugc.aweme.SubtitleItem;
import com.ss.ugc.aweme.large_font_mode_api.enums.FontMode;
import com.ss.ugc.aweme.large_font_mode_api.service.ILargeFontModeService;
import com.ss.ugc.aweme.large_font_mode_impl.service.LargeFontModeService;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import io.reactivex.schedulers.Schedulers;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS391S0000000_33;
import kotlin.jvm.internal.ALambdaS82S0201000_33;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;

/* loaded from: classes28.dex */
public final class PinchSubtitlePresenter extends AbstractC1072510duI {
    public final DuxTextView k;
    public boolean l;

    /* renamed from: m, reason: collision with root package name */
    public Disposable f11565m;
    public Disposable n;
    public long o;
    public final C841580Wt7 p;

    @Override // X.AbstractC1072510duI
    public final void LJIILJJIL() {
        float fontScale;
        FontMode fontMode;
        Aweme aweme;
        ClaInfo claInfo;
        List<SubtitleItem> list;
        C1658270t94 c1658270t94 = this.b;
        if (c1658270t94 == null || (aweme = c1658270t94.LJII) == null || (claInfo = aweme.claInfo) == null || (list = claInfo.list) == null || !(!list.isEmpty())) {
            this.k.setVisibility(8);
        }
        ILargeFontModeService iLargeFontModeServiceLIZ = LargeFontModeService.LIZ();
        if (iLargeFontModeServiceLIZ != null && (fontMode = iLargeFontModeServiceLIZ.getFontMode()) != null) {
            fontScale = fontMode.getFontScale();
        } else {
            fontScale = 1.0f;
        }
        this.k.setTextSize(0, Math.min(fontScale, 1.15f) * MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 14, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:74:0x00f7  */
    @Override // X.AbstractC1072510duI
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJIIL() {
        /*
            Method dump skipped, instructions count: 250
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.pinch.inner.presenter.PinchSubtitlePresenter.LJIIL():void");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PinchSubtitlePresenter(View rootView, DuxTextView subtitleTv) {
        super(rootView);
        Intrinsics.checkNotNullParameter(rootView, "rootView");
        Intrinsics.checkNotNullParameter(subtitleTv, "subtitleTv");
        this.k = subtitleTv;
        this.o = -1L;
        this.p = new C841580Wt7(subtitleTv);
    }

    public final void LJIJ(boolean z, boolean z2) {
        InterfaceC1659530tB6 interfaceC1659530tB6;
        FeedPlayerContext feedPlayerContext;
        if (z) {
            LJIIZILJ(C23646098f.LIZIZ(), z2, false);
            return;
        }
        C1658270t94 c1658270t94 = this.b;
        if (c1658270t94 != null && (interfaceC1659530tB6 = c1658270t94.LJIIZILJ) != null && (feedPlayerContext = interfaceC1659530tB6.feedPlayerContext()) != null) {
            feedPlayerContext.LJJIJIIJIL(false);
        }
        this.k.setVisibility(8);
    }

    public final void LJIJI(long j, String str) {
        float fLJII;
        InterfaceC1659530tB6 interfaceC1659530tB6;
        FeedPlayerContext feedPlayerContext;
        C1658410t9I c1658410t9I;
        if (TextUtils.isEmpty(str)) {
            this.k.setVisibility(8);
            return;
        }
        if (!this.l && !TextUtils.isEmpty(str) && (!C1655760t51.LIZIZ.LIZIZ(this.h) || (c1658410t9I = this.f) == null || !c1658410t9I.Sf0())) {
            this.k.setVisibility(0);
        }
        C1658270t94 c1658270t94 = this.b;
        if (c1658270t94 != null && (interfaceC1659530tB6 = c1658270t94.LJIIZILJ) != null && (feedPlayerContext = interfaceC1659530tB6.feedPlayerContext()) != null) {
            fLJII = feedPlayerContext.LJII();
        } else {
            fLJII = 1.0f;
        }
        C841580Wt7 c841580Wt7 = this.p;
        Intrinsics.checkNotNull(str);
        c841580Wt7.LIZ(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 254, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), (long) (j / fLJII), str);
    }

    public final void LJIIZILJ(int i, boolean z, boolean z2) {
        Aweme aweme;
        int i2;
        OriginalLanguageInfo originalLanguageInfo;
        InterfaceC1659530tB6 interfaceC1659530tB6;
        FeedPlayerContext feedPlayerContext;
        OriginalLanguageInfo originalLanguageInfo2;
        List<SubtitleItem> list;
        Object next;
        Long lValueOf;
        InterfaceC1659530tB6 interfaceC1659530tB62;
        FeedPlayerContext feedPlayerContext2;
        C1658270t94 c1658270t94;
        InterfaceC1659530tB6 interfaceC1659530tB63;
        FeedPlayerContext feedPlayerContext3;
        C1658270t94 c1658270t942 = this.b;
        if (c1658270t942 != null && (aweme = c1658270t942.LJII) != null) {
            if (i != -1) {
                i2 = i;
            } else {
                ClaInfo claInfo = aweme.claInfo;
                if (claInfo != null && (originalLanguageInfo = claInfo.originalLanguageInfo) != null) {
                    i2 = originalLanguageInfo.languageId;
                } else {
                    i2 = 0;
                }
            }
            ClaInfo claInfo2 = aweme.claInfo;
            if (claInfo2 != null && (list = claInfo2.list) != null) {
                Iterator<T> it = list.iterator();
                while (true) {
                    if (it.hasNext()) {
                        next = it.next();
                        if (((SubtitleItem) next).languageId == i2) {
                            break;
                        }
                    } else {
                        next = null;
                        break;
                    }
                }
                SubtitleItem subtitleItem = (SubtitleItem) next;
                if (subtitleItem != null && (lValueOf = Long.valueOf(subtitleItem.subId)) != null) {
                    if (!z && (c1658270t94 = this.b) != null && (interfaceC1659530tB63 = c1658270t94.LJIIZILJ) != null && (feedPlayerContext3 = interfaceC1659530tB63.feedPlayerContext()) != null) {
                        feedPlayerContext3.LJJIJIIJIL(true);
                    }
                    C1658270t94 c1658270t943 = this.b;
                    if (c1658270t943 != null && (interfaceC1659530tB62 = c1658270t943.LJIIZILJ) != null && (feedPlayerContext2 = interfaceC1659530tB62.feedPlayerContext()) != null) {
                        feedPlayerContext2.LJJIJIIJI(null, lValueOf.longValue());
                    }
                    if (z2) {
                        SubtitleAndTranslationApi.LIZ.getClass();
                        this.f11565m = C1671070tTi.LIZ().switchLanguage(i).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS120S0100000_33((Function1) AFLambdaS391S0000000_33.get$arr$(219), 71));
                        return;
                    }
                    return;
                }
            }
            ClaInfo claInfo3 = aweme.claInfo;
            if (claInfo3 != null && (originalLanguageInfo2 = claInfo3.originalLanguageInfo) != null && originalLanguageInfo2.canTranslateRealtime) {
                if (!TextUtils.isEmpty(this.k.getText())) {
                    this.k.setVisibility(0);
                }
                String aid = aweme.getAid();
                if (aid == null) {
                    return;
                }
                SubtitleAndTranslationApi.LIZ.getClass();
                this.n = C1671070tTi.LIZ().realTimeTranslate(aid, i2).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS120S0100000_33((Function1) new ALambdaS82S0201000_33(this, i2, aweme, 14), 71));
                return;
            }
            if (!z) {
                return;
            }
            C1658270t94 c1658270t944 = this.b;
            if (c1658270t944 != null && (interfaceC1659530tB6 = c1658270t944.LJIIZILJ) != null && (feedPlayerContext = interfaceC1659530tB6.feedPlayerContext()) != null) {
                feedPlayerContext.LJJIJIIJIL(false);
            }
            this.k.setVisibility(8);
        }
    }
}
