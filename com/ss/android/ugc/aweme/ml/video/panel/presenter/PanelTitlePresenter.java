package com.ss.android.ugc.aweme.ml.video.panel.presenter;

import X.C2384121IEl;
import X.C850500XHx;
import Y.ACListenerS18S0200000_4;
import Y.AObserverS390S0200000_20;
import android.content.Context;
import android.graphics.drawable.Drawable;
import android.text.SpannableStringBuilder;
import android.text.TextPaint;
import android.text.TextUtils;
import android.util.TypedValue;
import android.view.View;
import android.widget.TextView;
import androidx.core.content.ContextCompat;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.Observer;
import com.GlobalProxyLancet;
import com.bytedance.dux.text.DuxTextView;
import com.bytedance.dux.tools.ViewExtensionsKt;
import com.bytedance.ies.dmt.ui.common.CenterImageSpan;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.utils.ScreenUtils;
import com.ss.android.ugc.aweme.exp.PaymentUnPaid2BuyOptExperiment;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.kiwi.presenter.QFragmentPresenter;
import com.ss.android.ugc.aweme.kiwi.util.Query;
import com.ss.android.ugc.aweme.lvideo.MetaInfo2;
import com.ss.android.ugc.aweme.ml.video.ab.LongVideoPanelExp;
import com.ss.android.ugc.aweme.ml.video.panel.model.EpisodePanelEnterParams;
import com.ss.ugc.aweme.ContentChargeStruct;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.ALambdaS851S0100000_20;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.math.MathKt__MathJVMKt;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes14.dex */
public final class PanelTitlePresenter extends QFragmentPresenter {
    public final Lazy a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PanelTitlePresenter(Fragment fragment) {
        super(fragment);
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        this.a = LazyKt__LazyJVMKt.lazy(new ALambdaS851S0100000_20(this, 527));
    }

    @Override // com.ss.android.ugc.aweme.kiwi.presenter.QFragmentPresenter
    public final void onBind(final QModel qModel) {
        int screenWidth;
        int iRoundToInt;
        if (!hasBind() && (qModel instanceof EpisodePanelEnterParams)) {
            View viewViewNullable = getQuery().find(R.id.iv_close).viewNullable();
            if (viewViewNullable != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewViewNullable, new ACListenerS18S0200000_4(viewViewNullable, this, 265));
            }
            final DuxTextView duxTextView = (DuxTextView) getQuery().find(R.id.tv_title).viewNullable();
            if (duxTextView == null) {
                return;
            }
            final Ref.IntRef intRef = new Ref.IntRef();
            EpisodePanelEnterParams episodePanelEnterParams = (EpisodePanelEnterParams) qModel;
            if (episodePanelEnterParams.e) {
                screenWidth = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 340, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
                iRoundToInt = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 70, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
            } else {
                screenWidth = ScreenUtils.getScreenWidth(getQContext().context());
                iRoundToInt = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 70, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
            }
            intRef.element = screenWidth - iRoundToInt;
            duxTextView.setText(episodePanelEnterParams.a);
            duxTextView.setMaxWidth(intRef.element);
            ((C850500XHx) this.a.getValue()).e.observe(getQContext().lifecycleOwner(), new Observer() { // from class: X.0XII
                @Override // androidx.lifecycle.Observer
                public final void onChanged(Object obj) {
                    ContentChargeStruct contentChargeStruct;
                    C2384121IEl albumInfo;
                    int i;
                    MetaInfo2 meta = (MetaInfo2) obj;
                    Intrinsics.checkNotNullParameter(meta, "meta");
                    if (C850490XHw.LIZIZ(meta) > 1 && !LongVideoPanelExp.LIZ()) {
                        if (((EpisodePanelEnterParams) qModel).e) {
                            ViewExtensionsKt.makeGone(duxTextView);
                        }
                        this.getQuery().find(R.id._2vb_res_0x7f0abb68).gone();
                    } else {
                        ViewExtensionsKt.LJIIIIZZ(duxTextView);
                        C2384121IEl albumInfo2 = meta.getAlbumInfo();
                        if (albumInfo2 != null && (contentChargeStruct = albumInfo2.LJJIZ) != null && contentChargeStruct.isChargeContent && !PaymentUnPaid2BuyOptExperiment.LIZ() && (albumInfo = meta.getAlbumInfo()) != null && (i = albumInfo.LJJJIL) > 0 && meta.getEpisodePageType() != 2) {
                            TextView textView = (TextView) this.getQuery().find(R.id._2vb_res_0x7f0abb68).viewNullable();
                            if (textView != null) {
                                Ref.IntRef intRef2 = intRef;
                                ViewExtensionsKt.LJIIIIZZ(textView);
                                TextPaint paint = textView.getPaint();
                                StringBuilder sb = StringBuilderCache.get();
                                sb.append((char) 21547);
                                sb.append(i);
                                sb.append("集付费");
                                String strRelease = StringBuilderCache.release(sb);
                                intRef2.element -= (int) paint.measureText(strRelease);
                                textView.setText(strRelease);
                            }
                        } else {
                            this.getQuery().find(R.id._2vb_res_0x7f0abb68).gone();
                        }
                        duxTextView.setMaxWidth(intRef.element);
                    }
                    this.LLJJL(meta, (EpisodePanelEnterParams) qModel);
                    ((C850500XHx) this.a.getValue()).j.observe(this.getQContext().lifecycleOwner(), new AObserverS390S0200000_20(this, qModel, 8));
                }
            });
        }
    }

    public final void LLJJL(MetaInfo2 metaInfo2, EpisodePanelEnterParams episodePanelEnterParams) {
        String str;
        List<Integer> list;
        Integer num;
        String str2;
        Drawable drawable;
        if (LongVideoPanelExp.LIZ()) {
            Query queryFind = getQuery().find(R.id.tv_desc);
            Context context = getQContext().context();
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
            C2384121IEl albumInfo = metaInfo2.getAlbumInfo();
            if (albumInfo != null) {
                str = albumInfo.LJJJJL;
            } else {
                str = null;
            }
            if (!TextUtils.isEmpty(str)) {
                spannableStringBuilder.append((CharSequence) str);
                spannableStringBuilder.append((CharSequence) "播放");
                spannableStringBuilder.append((CharSequence) "·");
                if (episodePanelEnterParams.e) {
                    drawable = ContextCompat.getDrawable(context, R.drawable.__res_0x7f084407);
                } else {
                    drawable = ContextCompat.getDrawable(context, R.drawable.__res_0x7f084406);
                }
                if (drawable != null) {
                    drawable.setBounds(0, 0, MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 10, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 2, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
                    spannableStringBuilder.setSpan(new CenterImageSpan(drawable), StringsKt__StringsKt.getLastIndex(spannableStringBuilder), spannableStringBuilder.length(), 17);
                }
            }
            C2384121IEl albumInfo2 = metaInfo2.getAlbumInfo();
            if (albumInfo2 != null && (list = albumInfo2.LJIJJ) != null && (num = (Integer) CollectionsKt___CollectionsKt.firstOrNull((List) list)) != null) {
                int iIntValue = num.intValue();
                C2384121IEl albumInfo3 = metaInfo2.getAlbumInfo();
                if (albumInfo3 != null) {
                    int i = albumInfo3.LJIILLIIL;
                    if (iIntValue == 4) {
                        str2 = "期";
                    } else {
                        str2 = "集";
                    }
                    C2384121IEl albumInfo4 = metaInfo2.getAlbumInfo();
                    if (albumInfo4 != null && albumInfo4.LIZJ == 2) {
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append(i);
                        sb.append(str2);
                        sb.append((char) 20840);
                        spannableStringBuilder.append((CharSequence) StringBuilderCache.release(sb));
                    } else {
                        spannableStringBuilder = new SpannableStringBuilder("更新中");
                    }
                }
            }
            queryFind.text(spannableStringBuilder);
            queryFind.visible();
            return;
        }
        getQuery().find(R.id.tv_desc).gone();
    }
}
