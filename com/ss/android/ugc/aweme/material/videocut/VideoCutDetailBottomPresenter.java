package com.ss.android.ugc.aweme.material.videocut;

import X.C03WC;
import X.C1325050kTc;
import X.C1325320kU3;
import X.C1325340kU5;
import X.C1325540kUP;
import X.C19815712Ye;
import X.InterfaceC1325310kU2;
import X.InterfaceC2287261EXx;
import Y.AConsumerS115S0100000_28;
import android.content.Context;
import android.net.Uri;
import android.text.SpannableString;
import android.text.method.LinkMovementMethod;
import android.widget.TextView;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.ies.ugc.statisticlogger.DeviceidManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.facebook.drawee.view.SimpleDraweeView;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.common.widget.VerticalViewPager;
import com.ss.android.ugc.aweme.detail.extensions.IDetailFeedContext;
import com.ss.android.ugc.aweme.detail.extensions.ui.DetailFeedQPresenter;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.kiwi.util.Query;
import com.ss.android.ugc.aweme.material.IFamiliarVideoCutService;
import com.ss.android.ugc.aweme.material.VideoCutDetailApi;
import com.ss.android.ugc.aweme.material.VideoCutDetailUtils;
import com.ss.android.ugc.aweme.material.service.FamiliarVideoCutServiceImpl;
import com.ss.android.ugc.aweme.material.videocut.VideoCutDetailBottomPresenter;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.ugc.aweme.large_font_mode_impl.service.LargeFontModeService;
import io.reactivex.disposables.Disposable;
import java.util.Map;
import kotlin.Lazy;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS912S0100000_28;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt___RangesKt;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes22.dex */
public final class VideoCutDetailBottomPresenter extends DetailFeedQPresenter<VideoCutDetailFeedParamNew> {
    public int a;
    public final C1325340kU5 b;
    public Query c;
    public Query d;
    public Query e;
    public Query f;
    public Query g;
    public C19815712Ye h;
    public DownloadButton i;

    @Override // com.ss.android.ugc.aweme.kiwi.presenter.QPresenter
    public final void onUnBind() {
        VerticalViewPager verticalViewPagerLJFF = getFeedContext().feedViewPagerContext().LJFF();
        if ((verticalViewPagerLJFF instanceof VerticalViewPager) && verticalViewPagerLJFF != null) {
            verticalViewPagerLJFF.LJJIJIL(this.b);
        }
        DownloadButton downloadButton = this.i;
        if (downloadButton != null) {
            EventBusWrapper.unregister(downloadButton);
        }
    }

    public final String T() throws JSONException {
        String str;
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("mv_source", "aweme_feed_bar");
        jSONObject.put("videocut_group_id", getFeedParam().getItemId());
        StringBuilder sb = StringBuilderCache.get();
        sb.append("videocut://template/detail?enter_from=");
        if (AppContextManager.INSTANCE.isDouyinLite()) {
            str = "aweme_lite_bottom_bar";
        } else {
            str = "aweme_bottom_bar";
        }
        sb.append(str);
        sb.append("&template_id=");
        sb.append(getFeedParam().getTemplateId());
        sb.append("&aweme_item_id=");
        sb.append(getFeedParam().getItemId());
        sb.append("&vt_time_stamp=");
        sb.append(System.currentTimeMillis());
        sb.append("&aweme_callback_params=");
        sb.append(jSONObject);
        String strRelease = StringBuilderCache.release(sb);
        Map mapMapOf = MapsKt__MapsKt.mapOf(TuplesKt.to("author_id", getFeedParam().getAuthorId()), TuplesKt.to("from_entrance", getFeedParam().getFromEntrance()), TuplesKt.to("diversion_enter_from", getFeedParam().getEventType()));
        Uri uri = Uri.parse(strRelease);
        Lazy lazy = VideoCutDetailUtils.LIZIZ;
        Intrinsics.checkNotNull(uri);
        boolean zLJIILIIL = VideoCutDetailUtils.LJIILIIL(uri, mapMapOf);
        Uri.Builder builderBuildUpon = uri.buildUpon();
        for (Map.Entry entry : mapMapOf.entrySet()) {
            builderBuildUpon.appendQueryParameter((String) entry.getKey(), (String) entry.getValue());
        }
        if (zLJIILIIL) {
            Lazy lazy2 = VideoCutDetailUtils.LIZIZ;
            Intrinsics.checkNotNull(builderBuildUpon);
            VideoCutDetailUtils.LIZIZ(builderBuildUpon);
        }
        builderBuildUpon.appendQueryParameter("from_app_name", AppContextManager.INSTANCE.getAppName());
        String string = builderBuildUpon.build().toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return string;
    }

    public final void U() {
        Pair pair;
        String coverUrl;
        boolean z;
        String str;
        float currentFontScale = LargeFontModeService.LIZ().getCurrentFontScale();
        C19815712Ye c19815712Ye = this.h;
        String title = null;
        if (c19815712Ye == null || c19815712Ye.LJFF() == null || c19815712Ye.LJII() == null || c19815712Ye.LJI() == null || c19815712Ye.LJIIIIZZ() == null || c19815712Ye.LIZLLL() == null || c19815712Ye.LJ() == null || c19815712Ye.LIZIZ() == null) {
            this.h = null;
            pair = TuplesKt.to("", "");
        } else {
            IFamiliarVideoCutService iFamiliarVideoCutServiceLJIJJ = FamiliarVideoCutServiceImpl.LJIJJ();
            Context context = getQContext().context();
            StringBuilder sb = StringBuilderCache.get();
            sb.append(c19815712Ye.LIZJ());
            sb.append(' ');
            sb.append(c19815712Ye.LJIIJJI());
            sb.append(' ');
            sb.append(c19815712Ye.LJII());
            sb.append(' ');
            sb.append(c19815712Ye.LJFF());
            sb.append(' ');
            sb.append(c19815712Ye.LIZLLL());
            String strRelease = StringBuilderCache.release(sb);
            String strLJII = c19815712Ye.LJII();
            Intrinsics.checkNotNull(strLJII);
            String strLJIIIIZZ = c19815712Ye.LJIIIIZZ();
            Intrinsics.checkNotNull(strLJIIIIZZ);
            String strLJFF = c19815712Ye.LJFF();
            Intrinsics.checkNotNull(strLJFF);
            String strLJI = c19815712Ye.LJI();
            Intrinsics.checkNotNull(strLJI);
            String strLIZLLL = c19815712Ye.LIZLLL();
            Intrinsics.checkNotNull(strLIZLLL);
            String strLJ = c19815712Ye.LJ();
            Intrinsics.checkNotNull(strLJ);
            SpannableString spannableStringLIZ = iFamiliarVideoCutServiceLJIJJ.LIZ(context, strRelease, strLJII, strLJIIIIZZ, strLJFF, strLJI, strLIZLLL, strLJ);
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("开发者：");
            sb2.append(c19815712Ye.LIZIZ());
            pair = TuplesKt.to(spannableStringLIZ, StringBuilderCache.release(sb2));
        }
        CharSequence charSequence = (CharSequence) pair.getFirst();
        CharSequence charSequence2 = (CharSequence) pair.getSecond();
        Query queryFind = getQuery().find(R.id.evf);
        this.d = queryFind;
        Context context2 = getView().getContext();
        Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
        boolean z2 = true;
        if (V(context2)) {
            queryFind.textSize(1, 9.0f);
        } else {
            queryFind.textSize(1, UIUtils.px2dip(getView().getContext(), ((TextView) queryFind.view()).getTextSize() / currentFontScale) * 1.0f);
        }
        queryFind.text(charSequence);
        ((TextView) queryFind.view()).setMovementMethod(LinkMovementMethod.getInstance());
        Query queryFind2 = getQuery().find(R.id.evg);
        this.e = queryFind2;
        Context context3 = getView().getContext();
        Intrinsics.checkNotNullExpressionValue(context3, "getContext(...)");
        if (V(context3)) {
            queryFind2.textSize(1, 9.0f);
        } else {
            queryFind2.textSize(1, UIUtils.px2dip(getView().getContext(), ((TextView) queryFind2.view()).getTextSize() / currentFontScale) * 1.0f);
        }
        queryFind2.text(charSequence2);
        Query queryFind3 = getQuery().find(R.id.z_7);
        this.f = queryFind3;
        SimpleDraweeView simpleDraweeView = (SimpleDraweeView) queryFind3.view();
        TemplateInfo templateInfo = getFeedParam().getTemplateInfo();
        if (templateInfo != null) {
            coverUrl = templateInfo.getCoverUrl();
        } else {
            coverUrl = null;
        }
        simpleDraweeView.setImageURI(coverUrl);
        Query queryFind4 = getQuery().find(R.id.z_1_res_0x7f0aab3a);
        this.g = queryFind4;
        queryFind4.textSize(1, UIUtils.px2dip(getView().getContext(), ((TextView) queryFind4.view()).getTextSize() / currentFontScale) * 1.0f);
        TemplateInfo templateInfo2 = getFeedParam().getTemplateInfo();
        if (templateInfo2 != null) {
            title = templateInfo2.getTitle();
        }
        queryFind4.text(title);
        DownloadButton downloadButton = (DownloadButton) getQuery().find(R.id.ocy).view();
        this.i = downloadButton;
        if (this.h == null) {
            z = true;
        } else {
            z = false;
        }
        StringBuilder sb3 = StringBuilderCache.get();
        if (AppContextManager.INSTANCE.isDouyinLite()) {
            str = "https://ugapk.com/cGDy";
        } else {
            str = "https://z.editorjianying.com/XH52";
        }
        sb3.append(str);
        sb3.append("?did=");
        sb3.append(DeviceidManager.INSTANCE.tryGetDeviceId());
        String url = StringBuilderCache.release(sb3);
        InterfaceC1325310kU2 interfaceC1325310kU2 = new InterfaceC1325310kU2() { // from class: X.0kU4
            @Override // X.InterfaceC1325310kU2
            public final void LIZ(boolean z3) {
                int i;
                int i2;
                int i3;
                Query query = this.LIZ.d;
                int i4 = 8;
                if (query != null) {
                    if (z3) {
                        i3 = 8;
                    } else {
                        i3 = 0;
                    }
                    query.visibility(i3);
                }
                Query query2 = this.LIZ.e;
                if (query2 != null) {
                    if (z3) {
                        i2 = 8;
                    } else {
                        i2 = 0;
                    }
                    query2.visibility(i2);
                }
                Query query3 = this.LIZ.f;
                if (query3 != null) {
                    if (z3) {
                        i = 0;
                    } else {
                        i = 8;
                    }
                    query3.visibility(i);
                }
                Query query4 = this.LIZ.g;
                if (query4 != null) {
                    if (z3) {
                        i4 = 0;
                    }
                    query4.visibility(i4);
                }
            }
        };
        ALambdaS912S0100000_28 aLambdaS912S0100000_28 = new ALambdaS912S0100000_28(this, 224);
        VideoCutDetailFeedParamNew feedParam = getFeedParam();
        downloadButton.getClass();
        Intrinsics.checkNotNullParameter(url, "url");
        downloadButton.h = feedParam;
        downloadButton.f = url;
        downloadButton.g = interfaceC1325310kU2;
        downloadButton.i = aLambdaS912S0100000_28;
        if (!downloadButton.LIZIZ() && !z) {
            EventBusWrapper.register(downloadButton);
            Context context4 = downloadButton.getContext();
            Intrinsics.checkNotNullExpressionValue(context4, "getContext(...)");
            C1325540kUP.LIZJ(context4);
        }
        if (!downloadButton.LIZIZ() && !z) {
            z2 = false;
        }
        interfaceC1325310kU2.LIZ(z2);
        Query queryFind5 = getQuery().find(R.id._4ek_res_0x7f0ac561);
        this.c = queryFind5;
        queryFind5.visibility(0);
        VerticalViewPager verticalViewPagerLJFF = getFeedContext().feedViewPagerContext().LJFF();
        if ((verticalViewPagerLJFF instanceof VerticalViewPager) && verticalViewPagerLJFF != null) {
            verticalViewPagerLJFF.LJIIIZ(this.b);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r0v1, types: [X.0kU5] */
    public VideoCutDetailBottomPresenter(IDetailFeedContext<VideoCutDetailFeedParamNew> context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        this.b = new InterfaceC2287261EXx() { // from class: X.0kU5
            @Override // X.InterfaceC2287261EXx
            public final /* synthetic */ void RR() {
            }

            @Override // X.InterfaceC2287261EXx
            public final /* synthetic */ void onCurrentPageDataChanged() {
            }

            @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
            public final void onPageScrollStateChanged(int i) {
            }

            @Override // X.InterfaceC2287261EXx, androidx.viewpager.widget.ViewPager.OnPageChangeListener
            public final void onPageSelected(int i) {
                this.a.a = i;
            }

            @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
            public final void onPageScrolled(int i, float f, int i2) {
                boolean z;
                VideoCutDetailBottomPresenter videoCutDetailBottomPresenter = this.a;
                if (videoCutDetailBottomPresenter.a == i) {
                    z = true;
                } else {
                    z = false;
                }
                if (f == 0.0f) {
                    Query query = videoCutDetailBottomPresenter.c;
                    if (query != null) {
                        query.alpha(1.0f);
                        return;
                    }
                    return;
                }
                if (z) {
                    Query query2 = videoCutDetailBottomPresenter.c;
                    if (query2 == null) {
                        return;
                    }
                    query2.alpha(RangesKt___RangesKt.coerceAtLeast((0.5f - f) / 0.5f, 0.0f));
                    return;
                }
                Query query3 = videoCutDetailBottomPresenter.c;
                if (query3 == null) {
                    return;
                }
                query3.alpha(RangesKt___RangesKt.coerceAtLeast((f - 0.5f) / 0.5f, 0.0f));
            }
        };
    }

    public final boolean V(Context context) {
        boolean z;
        Intrinsics.checkNotNullParameter(context, "context");
        IFamiliarVideoCutService iFamiliarVideoCutServiceLJIJJ = FamiliarVideoCutServiceImpl.LJIJJ();
        if (UIUtils.px2dip(context, UIUtils.getScreenWidth(context)) <= 360) {
            z = true;
        } else {
            z = false;
        }
        if (!iFamiliarVideoCutServiceLJIJJ.LJIJI() || !z) {
            return false;
        }
        return true;
    }

    @Override // com.ss.android.ugc.aweme.detail.extensions.ui.DetailFeedQPresenter, com.ss.android.ugc.aweme.kiwi.presenter.QPresenter
    public final void onBind(QModel qModel) throws JSONException {
        super.onBind(qModel);
        JSONObject jSONObjectLIZJ = C1325320kU3.LIZJ(this);
        jSONObjectLIZJ.put("rank_index", getFeedContext().feedDataContext().getCurrentPosition() + 1);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("lv_bar_detail_page_video_play", jSONObjectLIZJ, "com.ss.android.ugc.aweme.material.videocut.VideoCutDetailEventUtilsKt", "com.ss.android.ugc.aweme.material.videocut.VideoCutDetailEventUtilsKt", "reportVideoPlay", "(Lcom/ss/android/ugc/aweme/material/videocut/VideoCutDetailBottomPresenter;)V", ProfileManager.VERSION);
    }

    @Override // com.ss.android.ugc.aweme.detail.extensions.ui.DetailFeedQPresenter
    public final void onFirstBind(QModel qModel) {
        Lazy lazy = VideoCutDetailUtils.LIZIZ;
        if (!VideoCutDetailUtils.LJIIIZ(getQContext().context())) {
            C1325050kTc c1325050kTc = VideoCutDetailApi.LIZ;
            String channelName = getFeedParam().getChannelName();
            c1325050kTc.getClass();
            Disposable disposableSubscribe = C1325050kTc.LIZ(channelName).subscribe(new AConsumerS115S0100000_28((Function1) new ALambdaS912S0100000_28(this, 225), 63), new AConsumerS115S0100000_28((Function1) new ALambdaS912S0100000_28(this, 226), 63));
            Intrinsics.checkNotNullExpressionValue(disposableSubscribe, "subscribe(...)");
            C03WC.LIZIZ(disposableSubscribe, getQContext().lifecycleOwner());
        } else {
            U();
        }
        TrackerAttributionWrapper.mobClickHelperOnEventV3("lv_bar_detail_page_show", C1325320kU3.LIZJ(this), "com.ss.android.ugc.aweme.material.videocut.VideoCutDetailEventUtilsKt", "com.ss.android.ugc.aweme.material.videocut.VideoCutDetailEventUtilsKt", "reportPageShow", "(Lcom/ss/android/ugc/aweme/material/videocut/VideoCutDetailBottomPresenter;)V", ProfileManager.VERSION);
    }
}
