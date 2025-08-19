package kotlin.jvm.internal;

import X.C1676760tct;
import X.C1691600u0p;
import X.C2227308hI;
import X.InterfaceC1659530tB6;
import X.InterfaceC1664930tJo;
import X.InterfaceC1676750tcs;
import X.InterfaceC1676770tcu;
import android.graphics.Bitmap;
import android.view.View;
import androidx.activity.result.ActivityResultCaller;
import com.bytedance.android.ug.UGFileUtilsKt;
import com.bytedance.dux.text.DuxTextView;
import com.bytedance.dux.tools.ViewExtensionsKt;
import com.bytedance.lighten.core.Lighten;
import com.bytedance.lighten.core.LightenImageRequestBuilder;
import com.bytedance.lighten.core.listener.DummyImageLoadListener;
import com.bytedance.lighten.loader.SmartImageView;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.ability.EzHomePage;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.feed.alien_card.frequency_control.FeedAlienCardControlUploadParams;
import com.ss.android.ugc.aweme.feed.detail_page_panel.preload.DPPFeedPreloadPresenter;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.Video;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.payment.experiment.PlayletIAAUISetting;
import com.ss.android.ugc.aweme.payment.qpresenter.ads.FeedAdsPaymentCardPresenterV2;
import com.ss.android.ugc.aweme.payment.qpresenter.lVideoAds.FeedLVideoAdsBlurCoverPresenter;
import com.ss.android.ugc.aweme.payment.qpresenter.lVideoAds.FeedLVideoAdsBlurCoverPresenter$generateBlurBlockView$1;
import com.ss.android.ugc.aweme.payment.util.AdsPaymentUIUtils;
import com.ss.android.ugc.aweme.player.base.IFeedPlayerAbility;
import java.util.Arrays;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS133S0101000_33;
import org.json.JSONObject;
import t.TimonTransmit;

/* loaded from: classes28.dex */
public class ALambdaS177S0101000_33 extends Lambda implements Function0 {
    public final int $t;
    public int i1;
    public Object l0;

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Object invoke() {
        switch (this.$t) {
            case 0:
                return invoke$0(this);
            case 1:
                return invoke$1(this);
            case 2:
                return invoke$2(this);
            case 3:
                return invoke$3(this);
            case 4:
                return invoke$4(this);
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS177S0101000_33 aLambdaS177S0101000_33) {
        ((InterfaceC1664930tJo) aLambdaS177S0101000_33.l0).LIZ().setBackgroundColor(aLambdaS177S0101000_33.i1);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS177S0101000_33 aLambdaS177S0101000_33) {
        DPPFeedPreloadPresenter dPPFeedPreloadPresenter = (DPPFeedPreloadPresenter) aLambdaS177S0101000_33.l0;
        dPPFeedPreloadPresenter.V(aLambdaS177S0101000_33.i1, dPPFeedPreloadPresenter.videoItemParams);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS177S0101000_33 aLambdaS177S0101000_33) {
        ActivityResultCaller activityResultCallerSY0;
        InterfaceC1676750tcs interfaceC1676750tcs;
        InterfaceC1659530tB6 interfaceC1659530tB6Ie;
        InterfaceC1676770tcu mainFragmentAbility = EzHomePage.INSTANCE.getMainFragmentAbility();
        if (mainFragmentAbility != null) {
            activityResultCallerSY0 = mainFragmentAbility.SY0();
        } else {
            activityResultCallerSY0 = null;
        }
        if (activityResultCallerSY0 instanceof InterfaceC1676750tcs) {
            interfaceC1676750tcs = (InterfaceC1676750tcs) activityResultCallerSY0;
        } else {
            interfaceC1676750tcs = null;
        }
        int i = 1;
        if (aLambdaS177S0101000_33.i1 != 1) {
            i = 0;
        }
        JSONObject jSONObject = (JSONObject) aLambdaS177S0101000_33.l0;
        C1676760tct c1676760tct = FeedAlienCardControlUploadParams.LJ;
        if (interfaceC1676750tcs != null) {
            interfaceC1659530tB6Ie = interfaceC1676750tcs.Ie();
        } else {
            interfaceC1659530tB6Ie = null;
        }
        if (!(interfaceC1659530tB6Ie instanceof InterfaceC1659530tB6)) {
            interfaceC1659530tB6Ie = null;
        }
        c1676760tct.getClass();
        return jSONObject.put("feed_card_frequency_control_params", C1676760tct.LIZIZ(interfaceC1659530tB6Ie, null, i));
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS177S0101000_33 aLambdaS177S0101000_33) {
        String strLIZ;
        DuxTextView duxTextView;
        if (aLambdaS177S0101000_33.i1 <= 0) {
            DuxTextView duxTextView2 = ((FeedAdsPaymentCardPresenterV2) aLambdaS177S0101000_33.l0).V;
            if (duxTextView2 != null) {
                ViewExtensionsKt.makeGone(duxTextView2);
            }
        } else {
            C1691600u0p c1691600u0p = (C1691600u0p) PlayletIAAUISetting.LIZIZ.getValue();
            if (c1691600u0p != null && (strLIZ = c1691600u0p.LIZ()) != null && (duxTextView = ((FeedAdsPaymentCardPresenterV2) aLambdaS177S0101000_33.l0).T) != null) {
                duxTextView.setText(strLIZ);
            }
            FeedAdsPaymentCardPresenterV2 feedAdsPaymentCardPresenterV2 = (FeedAdsPaymentCardPresenterV2) aLambdaS177S0101000_33.l0;
            DuxTextView duxTextView3 = feedAdsPaymentCardPresenterV2.V;
            if (duxTextView3 != null) {
                String string = feedAdsPaymentCardPresenterV2.getQContext().context().getString(R.string.__res_0x7f11664d);
                Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                String str = String.format(string, Arrays.copyOf(new Object[]{String.valueOf(aLambdaS177S0101000_33.i1)}, 1));
                Intrinsics.checkNotNullExpressionValue(str, "format(...)");
                duxTextView3.setText(str);
            }
            DuxTextView duxTextView4 = ((FeedAdsPaymentCardPresenterV2) aLambdaS177S0101000_33.l0).V;
            if (duxTextView4 != null) {
                ViewExtensionsKt.LJIIIIZZ(duxTextView4);
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$4(ALambdaS177S0101000_33 aLambdaS177S0101000_33) {
        Aweme aweme;
        Aweme aweme2;
        Video video;
        UrlModel cover;
        Video video2;
        final int height;
        IFeedPlayerAbility feedPlayerAbility;
        View videoView;
        IFeedPlayerAbility feedPlayerAbility2;
        View videoView2;
        Video video3;
        FeedLVideoAdsBlurCoverPresenter feedLVideoAdsBlurCoverPresenter = (FeedLVideoAdsBlurCoverPresenter) aLambdaS177S0101000_33.l0;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("blur view is not valid, retryTime=");
        sb.append(aLambdaS177S0101000_33.i1);
        feedLVideoAdsBlurCoverPresenter.LJJJJLI(StringBuilderCache.release(sb));
        int i = aLambdaS177S0101000_33.i1;
        if (i > 0) {
            FeedLVideoAdsBlurCoverPresenter feedLVideoAdsBlurCoverPresenter2 = (FeedLVideoAdsBlurCoverPresenter) aLambdaS177S0101000_33.l0;
            int i2 = i - 1;
            SmartImageView smartImageView = feedLVideoAdsBlurCoverPresenter2.E;
            if (smartImageView != null) {
                TimonTransmit.android_view_View_post(smartImageView, new FeedLVideoAdsBlurCoverPresenter$generateBlurBlockView$1(feedLVideoAdsBlurCoverPresenter2, i2));
            }
        } else if (i == 0) {
            final FeedLVideoAdsBlurCoverPresenter feedLVideoAdsBlurCoverPresenter3 = (FeedLVideoAdsBlurCoverPresenter) aLambdaS177S0101000_33.l0;
            Aweme aweme3 = feedLVideoAdsBlurCoverPresenter3.u;
            if ((aweme3 != null && (video3 = aweme3.getVideo()) != null && (cover = video3.getThumbCover()) != null) || (((aweme = feedLVideoAdsBlurCoverPresenter3.u) != null && (video2 = aweme.getVideo()) != null && (cover = video2.getMediumCover()) != null) || ((aweme2 = feedLVideoAdsBlurCoverPresenter3.u) != null && (video = aweme2.getVideo()) != null && (cover = video.getCover()) != null))) {
                VideoItemParams videoItemParams = feedLVideoAdsBlurCoverPresenter3.g;
                final int width = 0;
                if (videoItemParams != null && (feedPlayerAbility2 = videoItemParams.getFeedPlayerAbility()) != null && (videoView2 = feedPlayerAbility2.getVideoView()) != null) {
                    height = videoView2.getHeight();
                } else {
                    height = 0;
                }
                VideoItemParams videoItemParams2 = feedLVideoAdsBlurCoverPresenter3.g;
                if (videoItemParams2 != null && (feedPlayerAbility = videoItemParams2.getFeedPlayerAbility()) != null && (videoView = feedPlayerAbility.getVideoView()) != null) {
                    width = videoView.getWidth();
                }
                if (feedLVideoAdsBlurCoverPresenter3.E != null) {
                    LightenImageRequestBuilder lightenImageRequestBuilderLoad = Lighten.load(C2227308hI.LIZ(cover));
                    lightenImageRequestBuilderLoad.bitmapConfig(Bitmap.Config.ARGB_8888);
                    lightenImageRequestBuilderLoad.resize(width, height);
                    lightenImageRequestBuilderLoad.loadBitmap(new DummyImageLoadListener() { // from class: X.0tif
                        @Override // com.bytedance.lighten.core.listener.ImageLoadListener
                        public final void onFailed(Throwable th) {
                            String message;
                            FeedLVideoAdsBlurCoverPresenter feedLVideoAdsBlurCoverPresenter4 = feedLVideoAdsBlurCoverPresenter3;
                            StringBuilder sb2 = StringBuilderCache.get();
                            sb2.append("load bitmap by cover failed, ");
                            if (th != null) {
                                message = th.getMessage();
                            } else {
                                message = null;
                            }
                            sb2.append(message);
                            feedLVideoAdsBlurCoverPresenter4.LJJJJLI(StringBuilderCache.release(sb2));
                        }

                        @Override // com.bytedance.lighten.core.listener.ImageLoadListener
                        public final void onCompleted(Bitmap bitmap) {
                            FeedLVideoAdsBlurCoverPresenter feedLVideoAdsBlurCoverPresenter4 = feedLVideoAdsBlurCoverPresenter3;
                            StringBuilder sb2 = StringBuilderCache.get();
                            sb2.append("load bitmap by cover onCompleted, bitmap=");
                            sb2.append(bitmap);
                            feedLVideoAdsBlurCoverPresenter4.LJJJJLI(StringBuilderCache.release(sb2));
                            if (bitmap != null) {
                                FeedLVideoAdsBlurCoverPresenter feedLVideoAdsBlurCoverPresenter5 = feedLVideoAdsBlurCoverPresenter3;
                                int i3 = width;
                                int i4 = height;
                                feedLVideoAdsBlurCoverPresenter5.getClass();
                                AdsPaymentUIUtils.LIZJ(UGFileUtilsKt.getContext(), bitmap, i3, i4, new ALambdaS133S0101000_33(feedLVideoAdsBlurCoverPresenter5, -1, 15));
                            }
                        }
                    });
                }
            } else {
                SmartImageView smartImageView2 = feedLVideoAdsBlurCoverPresenter3.E;
                if (smartImageView2 != null) {
                    smartImageView2.setController(null);
                }
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS177S0101000_33(int i, FeedAdsPaymentCardPresenterV2 feedAdsPaymentCardPresenterV2, int i2) {
        super(0);
        this.$t = i2;
        this.i1 = i;
        this.l0 = feedAdsPaymentCardPresenterV2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS177S0101000_33(int i, JSONObject jSONObject, int i2) {
        super(0);
        this.$t = i2;
        this.i1 = i;
        this.l0 = jSONObject;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS177S0101000_33(DPPFeedPreloadPresenter dPPFeedPreloadPresenter, int i, int i2) {
        super(0);
        this.$t = i2;
        this.l0 = dPPFeedPreloadPresenter;
        this.i1 = i;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS177S0101000_33(InterfaceC1664930tJo interfaceC1664930tJo, int i, int i2) {
        super(0);
        this.$t = i2;
        this.l0 = interfaceC1664930tJo;
        this.i1 = i;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS177S0101000_33(FeedLVideoAdsBlurCoverPresenter feedLVideoAdsBlurCoverPresenter, int i, int i2) {
        super(0);
        this.$t = i2;
        this.l0 = feedLVideoAdsBlurCoverPresenter;
        this.i1 = i;
    }
}
