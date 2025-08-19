package com.ss.android.ugc.aweme.feed.mensa.external;

import X.C0TLJ;
import X.C1241470iIo;
import X.C1679880thv;
import X.C1682170tlc;
import X.C1699130uCy;
import X.C19RT;
import X.C19SJ;
import X.C19SK;
import X.C21583819Sf;
import X.C21588319Ty;
import X.C21620319cc;
import X.C21621719cq;
import X.C21629519e6;
import X.C399750Ff8;
import X.InterfaceC1659530tB6;
import android.content.Context;
import android.text.Layout;
import android.text.TextPaint;
import android.util.TypedValue;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.aweme.photos.service.PhotosService;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.experiment.FeedUiOptAB;
import com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder;
import com.ss.android.ugc.aweme.feed.desc.ui.ScrollMentionTextView;
import com.ss.android.ugc.aweme.feed.desc.utils.FeedDescExternalKt;
import com.ss.android.ugc.aweme.feed.detail_page_panel.config.DppAIPanelExp;
import com.ss.android.ugc.aweme.feed.experiment.FeedEnterDetailPageCoverAllExperiment;
import com.ss.android.ugc.aweme.feed.large_font.exp.FeedTitleLargeFontAdaption;
import com.ss.android.ugc.aweme.feed.mensa.config.JxTailLayoutOpt;
import com.ss.android.ugc.aweme.feed.mensa.config.MensaTailSpaceOpt;
import com.ss.android.ugc.aweme.feed.mensa.model.MensaContext;
import com.ss.android.ugc.aweme.feed.mensa.model.MensaParams;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.Video;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.feed.quick.helper.DescCommonHelper;
import com.ss.android.ugc.aweme.longvideoplus.api.ILongVideoPlusService;
import com.ss.android.ugc.aweme.ml.video.player.experiment.MLPlayerPublishTimeShowConfigExp;
import com.ss.android.ugc.aweme.utils.StringUtilsKt;
import com.ss.aweme.paas.AwemePaasTargetUtilsKt;
import com.ss.aweme.paas.CallScope;
import com.ss.ugc.aweme.large_font_mode_api.service.ILargeFontModeService;
import com.ss.ugc.aweme.large_font_mode_impl.service.LargeFontModeService;
import java.util.HashMap;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.internal.ALambdaS139S0110000_26;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;
import kotlin.text.StringsKt___StringsKt;

/* loaded from: classes40.dex */
public final class MensaCommonHelper {
    public static final MensaCommonHelper LIZ = new MensaCommonHelper();
    public static final HashMap<String, Integer> LIZIZ = new HashMap<>();

    public static boolean LJIIJ(Aweme aweme) {
        if (aweme == null || !C21629519e6.LJJJIL(aweme) || PhotosService.LIZIZ.LJJJ().isSlidesEnableDetail(aweme)) {
            return false;
        }
        return true;
    }

    public static boolean LIZ(MensaContext mensaContext) {
        Intrinsics.checkNotNullParameter(mensaContext, "mensaContext");
        if (mensaContext.getRenderCounter() > 1) {
            ILongVideoPlusService.LIZ.getClass();
            if (ILongVideoPlusService.Companion.LIZ().LJFF(C19RT.LIZIZ(mensaContext))) {
                return true;
            }
            return false;
        }
        return false;
    }

    public static int LIZJ(MensaParams params) {
        TextPaint paint;
        String eventType;
        int measuredWidth;
        InterfaceC1659530tB6 interfaceC1659530tB6;
        Intrinsics.checkNotNullParameter(params, "params");
        TextView textView = params.LIZIZ.LJIIIZ;
        IFeedViewHolder currentViewHolderP = null;
        if (textView != null) {
            paint = textView.getPaint();
        } else {
            paint = null;
        }
        VideoItemParams videoItemParams = params.LIZJ;
        if (videoItemParams != null) {
            eventType = videoItemParams.getEventType();
        } else {
            eventType = null;
        }
        try {
            VideoItemParams videoItemParams2 = params.LIZJ;
            if (videoItemParams2 != null && (interfaceC1659530tB6 = videoItemParams2.mFeedContext) != null) {
                currentViewHolderP = interfaceC1659530tB6.getCurrentViewHolderP();
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.f.men1.ext.men4", "gduwid1", "java/lang/Throwable", ProfileManager.VERSION);
        }
        int measuredWidth2 = 0;
        if (!C1682170tlc.LIZ(currentViewHolderP, params.LIZ, eventType)) {
            return 0;
        }
        ImageView imageView = params.LIZIZ.LJIIIIZZ;
        if (imageView != null) {
            if (imageView.getMeasuredWidth() == 0) {
                imageView.measure(View.MeasureSpec.makeMeasureSpec(0, 0), 0);
            }
            measuredWidth2 = 0 + imageView.getMeasuredWidth();
        }
        TextView textView2 = params.LIZIZ.LJIIIZ;
        if (textView2 != null) {
            CharSequence text = textView2.getText();
            if (text == null) {
                text = "";
            }
            if (paint != null) {
                measuredWidth = MathKt__MathJVMKt.roundToInt(paint.measureText(text.toString()));
            } else {
                measuredWidth = textView2.getMeasuredWidth();
            }
            return measuredWidth2 + measuredWidth;
        }
        return measuredWidth2;
    }

    /* JADX WARN: Removed duplicated region for block: B:31:0x008a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static boolean LIZIZ(com.ss.android.ugc.aweme.feed.mensa.model.MensaParams r6) {
        /*
            java.lang.String r0 = "mensaParams"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r6, r0)
            com.ss.android.ugc.aweme.feed.model.Aweme r3 = r6.LIZ
            r5 = 0
            if (r3 != 0) goto Lb
            return r5
        Lb:
            X.19SL r0 = r6.LIZIZ
            com.ss.android.ugc.aweme.feed.desc.ui.ScrollMentionTextView r0 = r0.LIZ
            if (r0 == 0) goto L91
            android.content.Context r0 = r0.getContext()
            if (r0 == 0) goto L91
            com.ss.android.ugc.aweme.feed.model.VideoItemParams r4 = r6.LIZJ
            if (r4 != 0) goto L1c
            return r5
        L1c:
            java.util.List<X.19Rk> r0 = r6.LIZLLL
            java.util.ArrayList r2 = new java.util.ArrayList
            r2.<init>()
            java.util.Iterator r1 = r0.iterator()
        L27:
            boolean r0 = r1.hasNext()
            if (r0 == 0) goto L3d
            java.lang.Object r0 = r1.next()
            X.19Rk r0 = (X.InterfaceC21581719Rk) r0
            X.19SC r0 = r0.provideCommonConfigInterceptor()
            if (r0 == 0) goto L27
            r2.add(r0)
            goto L27
        L3d:
            com.ss.android.ugc.aweme.feed.mensa.external.MensaCommonHelper$forceShowExpand$2 r1 = com.ss.android.ugc.aweme.feed.mensa.external.MensaCommonHelper$forceShowExpand$2.INSTANCE
            java.util.List<java.lang.String> r0 = X.C21581419Rh.LIZ
            java.util.List r0 = X.C547420LSf.LIZ(r2, r1, r0)
            java.lang.Object r0 = kotlin.collections.CollectionsKt.firstOrNull(r0)
            X.19SC r0 = (X.C19SC) r0
            r1 = 1
            if (r0 == 0) goto L55
            boolean r0 = r0.forceShowExpand(r6, r3)
            if (r0 == 0) goto L55
            return r1
        L55:
            com.ss.android.ugc.aweme.IRelatedVideoService$Companion r1 = com.ss.android.ugc.aweme.IRelatedVideoService.Companion
            com.ss.android.ugc.aweme.IRelatedVideoService r0 = r1.get()
            r0.LJJIJIL()
            X.19Np r2 = X.C21571819Np.LIZ
            boolean r0 = r2.LJIILIIL(r3)
            if (r0 == 0) goto L8a
            com.ss.android.ugc.aweme.IRelatedVideoService r0 = r1.get()
            r0.LJJIJIL()
            java.lang.String r1 = r4.getEventType()
            java.lang.String r0 = "getEventType(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r0)
            boolean r0 = r2.LJ(r1)
            if (r0 == 0) goto L8a
            com.bytedance.ies.ugc.aweme.photos.service.PhotosService r0 = com.bytedance.ies.ugc.aweme.photos.service.PhotosService.LIZIZ
            boolean r0 = r0.LJIIL(r3)
            if (r0 != 0) goto L8a
            boolean r0 = LJIIJ(r3)
            if (r0 == 0) goto L90
        L8a:
            boolean r0 = r6.LJ()
            if (r0 == 0) goto L91
        L90:
            r5 = 1
        L91:
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.feed.mensa.external.MensaCommonHelper.LIZIZ(com.ss.android.ugc.aweme.feed.mensa.model.MensaParams):boolean");
    }

    public static int LJFF(MensaParams params) {
        TextPaint paint;
        String eventType;
        Object objCreateFailure;
        InterfaceC1659530tB6 interfaceC1659530tB6;
        Intrinsics.checkNotNullParameter(params, "params");
        TextView textView = params.LIZIZ.LJIIL;
        Object obj = null;
        if (textView != null) {
            paint = textView.getPaint();
        } else {
            paint = null;
        }
        VideoItemParams videoItemParams = params.LIZJ;
        if (videoItemParams != null) {
            eventType = videoItemParams.getEventType();
        } else {
            eventType = null;
        }
        try {
            VideoItemParams videoItemParams2 = params.LIZJ;
            if (videoItemParams2 != null && (interfaceC1659530tB6 = videoItemParams2.mFeedContext) != null) {
                objCreateFailure = interfaceC1659530tB6.getCurrentViewHolderP();
            } else {
                objCreateFailure = null;
            }
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.f.men1.ext.men4", "gjxduwid1", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        if (!Result.m1872isFailureimpl(objCreateFailure)) {
            obj = objCreateFailure;
        }
        int measuredWidth = 0;
        if (!LJIILIIL((IFeedViewHolder) obj, params.LIZ, eventType)) {
            return 0;
        }
        TextView textView2 = params.LIZIZ.LJIIL;
        if (textView2 != null) {
            CharSequence text = textView2.getText();
            if (text == null) {
                text = "";
            }
            if (paint != null) {
                measuredWidth = MathKt__MathJVMKt.roundToInt(paint.measureText(text.toString()));
            } else {
                measuredWidth = textView2.getMeasuredWidth();
            }
        }
        if (JxTailLayoutOpt.LIZ() && !MensaTailSpaceOpt.LIZ()) {
            return measuredWidth + MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 8, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
        }
        return measuredWidth;
    }

    public static void LJIILJJIL(MensaContext mContext, boolean z) {
        Intrinsics.checkNotNullParameter(mContext, "mContext");
        mContext.runOnUi(new ALambdaS139S0110000_26(mContext, z, 3));
    }

    public static int LJII(float f, TextPaint textPaint, CharSequence charSequence) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append((Object) charSequence);
        sb.append('_');
        sb.append(f);
        String strRelease = StringBuilderCache.release(sb);
        HashMap<String, Integer> map = LIZIZ;
        Integer num = map.get(strRelease);
        if (num != null) {
            return num.intValue();
        }
        int desiredWidth = (int) Layout.getDesiredWidth(charSequence, textPaint);
        map.put(strRelease, Integer.valueOf(desiredWidth));
        return desiredWidth;
    }

    public static void LJIIJJI(ScrollMentionTextView descView, FrameLayout.LayoutParams layoutParams, int i) {
        byte directionality;
        Intrinsics.checkNotNullParameter(descView, "descView");
        Intrinsics.checkNotNullParameter(layoutParams, "layoutParams");
        CharSequence text = descView.getText();
        Intrinsics.checkNotNull(text);
        Character orNull = StringsKt___StringsKt.getOrNull(text, 0);
        if (orNull == null) {
            layoutParams.gravity = 8388691;
            layoutParams.setMarginStart(i);
        } else if (descView.getTextDirection() == 1 && ((directionality = Character.getDirectionality(orNull.charValue())) == 1 || directionality == 2)) {
            layoutParams.gravity = 8388693;
            layoutParams.setMarginEnd(i);
        } else {
            layoutParams.gravity = 8388691;
            layoutParams.setMarginStart(i);
        }
    }

    public static boolean LJIIL(IFeedViewHolder iFeedViewHolder, Aweme aweme, String str) {
        Context context;
        if (aweme == null) {
            return false;
        }
        ILongVideoPlusService.LIZ.getClass();
        if (ILongVideoPlusService.Companion.LIZ().LJIIJ() && ILongVideoPlusService.Companion.LIZ().LJJ(aweme) && ILongVideoPlusService.Companion.LIZ().LJJJJ()) {
            return false;
        }
        if (!StringUtilsKt.isNonNullOrEmpty(aweme.getDesc()) && !aweme.isForwardAweme() && !C1699130uCy.LJIIIIZZ(aweme) && !C0TLJ.LIZ(aweme) && !aweme.isSeriesAweme() && !C399750Ff8.LIZ(aweme) && !C1682170tlc.LIZ(iFeedViewHolder, aweme, str)) {
            C21588319Ty c21588319Ty = C21588319Ty.LIZIZ;
            if (iFeedViewHolder != null) {
                context = iFeedViewHolder.getContext();
            } else {
                context = null;
            }
            if (!c21588319Ty.LIZJ(context, aweme, str) && !FeedEnterDetailPageCoverAllExperiment.LIZJ(aweme, str) && !C19SK.LIZ(aweme, str) && !DppAIPanelExp.LIZ(aweme, str)) {
                return false;
            }
        }
        return true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static boolean LJIILIIL(IFeedViewHolder iFeedViewHolder, Aweme aweme, String str) {
        Video video;
        boolean z;
        if (aweme == null || (video = aweme.getVideo()) == null || video.getDuration() <= 0) {
            return false;
        }
        if (!C21629519e6.LJJJIL(aweme) && !C21629519e6.LJJJJI(aweme) && !C21629519e6.LJJLIIIJLLLLLLLZ(aweme) && !C21621719cq.LJJ(iFeedViewHolder)) {
            z = true;
        } else {
            z = false;
        }
        CallScope callScope = new CallScope();
        AwemePaasTargetUtilsKt.getCurrentAppTarget();
        if (!callScope.getHasMatched()) {
            callScope.getCallResult();
            if (((Number) MLPlayerPublishTimeShowConfigExp.LIZ.getValue()).intValue() != 2 || !Intrinsics.areEqual(str, "homepage_mediumvideo")) {
                return false;
            }
            return true;
        }
        if (!((Boolean) callScope.getCallResult().value).booleanValue() || !z) {
            return false;
        }
        return true;
    }

    public static int LJI(MensaContext mContext, ScrollMentionTextView descView, boolean z) {
        TextPaint paint;
        int iRoundToInt;
        Intrinsics.checkNotNullParameter(mContext, "mContext");
        Intrinsics.checkNotNullParameter(descView, "descView");
        ScrollMentionTextView scrollMentionTextView = mContext.getMParams().LIZIZ.LIZ;
        int width = 0;
        if (scrollMentionTextView == null || (paint = scrollMentionTextView.getPaint()) == null) {
            return 0;
        }
        int iLIZJ = LIZJ(mContext.getMParams());
        if (iLIZJ != 0) {
            iLIZJ += MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 16, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
        }
        if (z) {
            iRoundToInt = MathKt__MathJVMKt.roundToInt(paint.measureText("... "));
        } else {
            iRoundToInt = 0;
        }
        TextView textView = C19RT.LJFF(mContext).LIZJ;
        int iRoundToInt2 = MathKt__MathJVMKt.roundToInt(descView.getPaint().measureText("详情"));
        if (textView != null) {
            width = textView.getWidth();
        }
        int iMax = Math.max(iRoundToInt2, width) + MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 6, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())) + iLIZJ + iRoundToInt;
        if (mContext.getMParams().LJJI) {
            return iMax + LJFF(mContext.getMParams());
        }
        return iMax;
    }

    public static void LJIIIZ(MensaContext mContext, ScrollMentionTextView scrollMentionTextView, boolean z) {
        float fLIZ;
        Intrinsics.checkNotNullParameter(mContext, "mContext");
        if (scrollMentionTextView.getOnSpanClickListener() == null) {
            C19SJ eventDispatcher = mContext.getEventDispatcher();
            if (eventDispatcher != null) {
                C21583819Sf c21583819Sf = eventDispatcher.LIZ;
                if (c21583819Sf == null) {
                    c21583819Sf = new C21583819Sf(mContext, eventDispatcher);
                    eventDispatcher.LIZ = c21583819Sf;
                }
                scrollMentionTextView.setOnSpanClickListener(c21583819Sf);
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("initializeSpanClickListener, sync: ");
            sb.append(z);
            C1241470iIo.LIZIZ(mContext, StringBuilderCache.release(sb), false);
        }
        if (scrollMentionTextView.getSpanStyle() != 1) {
            DescCommonHelper descCommonHelper = DescCommonHelper.LIZ;
            C21620319cc c21620319cc = C21620319cc.LIZIZ;
            C1679880thv c1679880thvLJI = c21620319cc.LIZJ().LJI();
            Integer numValueOf = null;
            if (c1679880thvLJI != null && Integer.valueOf(c1679880thvLJI.LIZ) != null) {
                C1679880thv c1679880thvLJI2 = c21620319cc.LIZJ().LJI();
                if (c1679880thvLJI2 != null) {
                    numValueOf = Integer.valueOf(c1679880thvLJI2.LIZ);
                }
                Intrinsics.checkNotNull(numValueOf);
                fLIZ = TypedValue.applyDimension(1, numValueOf.floatValue(), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics());
            } else if (FeedTitleLargeFontAdaption.LIZ()) {
                if (c21620319cc.dataService().LJI() != null) {
                    fLIZ = TypedValue.applyDimension(1, r0.LIZ, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics());
                } else {
                    fLIZ = TypedValue.applyDimension(1, 15, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics());
                }
            } else {
                fLIZ = FeedUiOptAB.LIZ(15.0f);
                ILargeFontModeService iLargeFontModeServiceLIZ = LargeFontModeService.LIZ();
                if (iLargeFontModeServiceLIZ != null) {
                    fLIZ = iLargeFontModeServiceLIZ.getSpecialPxSize(fLIZ);
                }
            }
            scrollMentionTextView.setSpanSize(fLIZ);
            scrollMentionTextView.setSpanColor(scrollMentionTextView.getCurrentTextColor());
            scrollMentionTextView.setSpanStyle(1);
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("initializeSpanStyle, sync: ");
            sb2.append(z);
            C1241470iIo.LIZIZ(mContext, StringBuilderCache.release(sb2), false);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:99:0x0244  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static int LIZLLL(com.ss.android.ugc.aweme.feed.mensa.model.MensaParams r15, boolean r16, java.lang.CharSequence r17) {
        /*
            Method dump skipped, instructions count: 908
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.feed.mensa.external.MensaCommonHelper.LIZLLL(com.ss.android.ugc.aweme.feed.mensa.model.MensaParams, boolean, java.lang.CharSequence):int");
    }

    public static int LJIIIIZZ(MensaContext mContext, ScrollMentionTextView view, CharSequence fullText, int i, int i2, int i3) {
        int i4;
        Intrinsics.checkNotNullParameter(mContext, "mContext");
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(fullText, "fullText");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("getTruncateTextLength, fullText:[");
        sb.append((Object) fullText);
        sb.append("], moreWidth:[");
        sb.append(i3);
        sb.append("], lastLineLength:[");
        sb.append(i2);
        sb.append("], endOfLastLine:[");
        sb.append(i);
        sb.append(']');
        C1241470iIo.LIZ(mContext, 4, "MensaCommonHelper", StringBuilderCache.release(sb), true);
        if (((Boolean) mContext.getMParams().LJJJJZI.getValue()).booleanValue()) {
            i4 = 2;
        } else {
            i4 = 3;
        }
        String string = "";
        try {
            string = FeedDescExternalKt.substringSafely(fullText, i - i4, i).toString();
            float desiredWidth = Layout.getDesiredWidth(string, view.getPaint());
            while (i4 < i2) {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("getTruncateTextLength loop, truncatedTextWidth: ");
                sb2.append(desiredWidth);
                C1241470iIo.LIZ(mContext, 4, "MensaCommonHelper", StringBuilderCache.release(sb2), true);
                if (desiredWidth >= i3) {
                    break;
                }
                i4++;
                string = FeedDescExternalKt.substringSafely(fullText, i - i4, i).toString();
                desiredWidth = Layout.getDesiredWidth(string, view.getPaint());
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.f.men1.ext.men4", "gtru2telen", "java/lang/Exception", ProfileManager.VERSION);
            C1241470iIo.LIZ(mContext, 6, "MensaCommonHelper", e.toString(), false);
        }
        C1241470iIo.LIZ(mContext, 4, "MensaCommonHelper", "getTruncateTextLength: truncatedText:[" + string + "], truncateTextLength:" + i4, false);
        return i4;
    }
}
