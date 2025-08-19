package com.bytedance.ies.ugc.aweme.hangout.feed.c2.config.card.publish;

import X.AbstractC2204171B8i;
import X.C0HQ8;
import X.C105Y;
import X.C1B63;
import X.C20293114Lu;
import X.C519560KJb;
import X.C520050KKy;
import X.InterfaceC2203121B4h;
import android.content.Context;
import android.graphics.BitmapFactory;
import android.graphics.drawable.Animatable;
import android.net.Uri;
import android.view.View;
import android.view.ViewStub;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.dux.tools.ViewExtensionsKt;
import com.bytedance.ies.dmt.ui.toast.DmtToast;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.ies.ugc.aweme.category.utils.CommonUtilsKt;
import com.bytedance.ies.ugc.aweme.category.utils.ViewUtilsKt;
import com.bytedance.lighten.core.CircleOptions;
import com.bytedance.lighten.core.ImageInfo;
import com.bytedance.lighten.core.Lighten;
import com.bytedance.lighten.core.LightenImageRequestBuilder;
import com.bytedance.lighten.core.ScaleType;
import com.bytedance.lighten.core.listener.DummyImageDisplayListener;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.FrescoHelper;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.base.ui.RemoteImageView;
import com.ss.android.ugc.aweme.base.widget.CircularProgressView;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.hangout.HangoutClientExtra;
import com.ss.android.ugc.aweme.feed.model.hangout.HangoutPublishInfo;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.services.publish.IPublishRetryService;
import com.ss.android.ugc.aweme.services.video.IAVPublishService;
import com.ss.android.ugc.aweme.shortvideo.publish.EndResult;
import com.ss.android.ugc.aweme.shortvideo.publish.PublishCallback;
import com.ss.android.ugc.aweme.shortvideo.publish.PublishModel;
import com.ss.android.ugc.aweme.shortvideo.publish.State;
import com.ss.android.ugc.aweme.userservice.api.UserNameUtils;
import com.ss.android.ugc.aweme.utils.NetworkUtils;
import java.io.File;
import kotlin.Deprecated;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS310S0000000_13;
import kotlin.jvm.internal.AFLambdaS322S0000000_24;
import kotlin.jvm.internal.AFLambdaS344S0000000_46;
import kotlin.jvm.internal.ALambdaS877S0100000_46;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.TypeIntrinsics;
import kotlin.ranges.RangesKt___RangesKt;

/* loaded from: classes42.dex */
public final class HangoutPublishCardBindPresenter extends AbstractC2204171B8i implements PublishCallback {
    public CircularProgressView progressView;
    public TextView tvProgress;
    public final Lazy vsProgress$delegate = CommonUtilsKt.LJJIIZ(new ALambdaS877S0100000_46(this, 49));
    public final Lazy ivCover$delegate = CommonUtilsKt.LJJIIZ(new ALambdaS877S0100000_46(this, 46));
    public final Lazy ivFail$delegate = CommonUtilsKt.LJJIIZ(new ALambdaS877S0100000_46(this, 47));
    public final Lazy ivAvatar$delegate = CommonUtilsKt.LJJIIZ(new ALambdaS877S0100000_46(this, 45));
    public int properWidth = (int) Math.floor(UIUtils.getScreenWidth(AppContextManager.INSTANCE.getApplicationContext()) / 2.0f);
    public final Lazy pageVM$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS877S0100000_46(this, 48));
    public final Lazy coverCircleBuilder$delegate = LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.NONE, (Function0) AFLambdaS310S0000000_13.get$arr$(33));
    public final Lazy publishService$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS322S0000000_24.get$arr$(14));
    public final Lazy retryService$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS344S0000000_46.get$arr$(14));

    @Override // com.ss.android.ugc.aweme.shortvideo.publish.PublishCallback
    public String getTag() {
        return "HangoutPublishViewHolder";
    }

    public final ImageView getIvFail() {
        return (ImageView) this.ivFail$delegate.getValue();
    }

    public final String LIZ() {
        HangoutClientExtra hangoutClientExtra;
        HangoutPublishInfo hangoutPublishInfoLJFF;
        String strLIZ;
        Aweme aweme = getAweme();
        if (aweme == null || (hangoutClientExtra = aweme.getHangoutClientExtra()) == null || (hangoutPublishInfoLJFF = hangoutClientExtra.LJFF()) == null || (strLIZ = hangoutPublishInfoLJFF.LIZ()) == null) {
            return "";
        }
        return strLIZ;
    }

    @Override // X.AbstractC2204171B8i
    public void onViewRecycled() {
        ((IAVPublishService) this.publishService$delegate.getValue()).removePublishCallback(this, LIZ());
        CircularProgressView circularProgressView = this.progressView;
        if (circularProgressView != null) {
            circularProgressView.setProgress(0.0f);
        }
    }

    @Override // X.AbstractC2204171B8i
    public void onCardClick() {
        IPublishRetryService iPublishRetryService;
        super.onCardClick();
        Context context = getPageContext().getContext();
        if (context == null) {
            context = AppContextManager.INSTANCE.getApplicationContext();
        }
        if (!NetworkUtils.isNetworkAvailable(context)) {
            DmtToast.makeNeutralToast(AppContextManager.INSTANCE.getApplicationContext(), R.string.network_unavailable).show();
            return;
        }
        FragmentActivity activity = getPageContext().getFragment().getActivity();
        if (activity != null && (iPublishRetryService = (IPublishRetryService) this.retryService$delegate.getValue()) != null) {
            iPublishRetryService.showCancelDialog(activity, LIZ());
        }
    }

    @Override // X.AbstractC2204171B8i
    public void onCardViewCreated(View itemView) {
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        super.onCardViewCreated(itemView);
        ViewStub viewStub = (ViewStub) this.vsProgress$delegate.getValue();
        if (viewStub != null) {
            viewStub.setLayoutResource(R.layout.__res_0x7f0d1521);
        }
    }

    @Override // X.AbstractC2204171B8i
    public void onBindData(Aweme aweme) {
        CircularProgressView circularProgressView;
        TextView textView;
        UrlModel avatarThumb;
        String coverFilePath;
        TextView textView2;
        User author;
        TextView textView3;
        String desc;
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        View view = (View) this.vsProgress$delegate.getValue();
        if (view != null) {
            ViewExtensionsKt.LJIIIIZZ(view);
        }
        View rootView = getRootView();
        String strLIZIZ = null;
        if (rootView != null) {
            circularProgressView = (CircularProgressView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(rootView, R.id.dl__res_0x7f0a1bc0);
        } else {
            circularProgressView = null;
        }
        this.progressView = circularProgressView;
        int i = 0;
        if (circularProgressView != null) {
            circularProgressView.setIndeterminate(false);
        }
        View rootView2 = getRootView();
        if (rootView2 != null) {
            textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(rootView2, R.id._1kf_res_0x7f0ab364);
        } else {
            textView = null;
        }
        this.tvProgress = textView;
        RemoteImageView remoteImageView = (RemoteImageView) this.ivAvatar$delegate.getValue();
        User author2 = aweme.getAuthor();
        if (author2 != null) {
            avatarThumb = author2.getAvatarThumb();
        } else {
            avatarThumb = null;
        }
        FrescoHelper.LJIIJJI(avatarThumb, remoteImageView);
        PublishModel publishModel = ((IAVPublishService) this.publishService$delegate.getValue()).getPublishModel(LIZ());
        if (publishModel != null) {
            coverFilePath = publishModel.getVideoCoverPath();
        } else {
            coverFilePath = null;
        }
        if (coverFilePath == null) {
            coverFilePath = "";
        }
        if (coverFilePath.length() == 0 && (coverFilePath = ((IAVPublishService) this.publishService$delegate.getValue()).getCoverFilePath(publishModel)) == null) {
            coverFilePath = "";
        }
        if (coverFilePath.length() > 0 && C0HQ8.LJIILL(coverFilePath)) {
            BitmapFactory.Options options = new BitmapFactory.Options();
            options.inJustDecodeBounds = true;
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_decodeFile(coverFilePath, options);
            int iCoerceIn = (int) (this.properWidth * RangesKt___RangesKt.coerceIn(RangesKt___RangesKt.coerceAtLeast(1, options.outHeight) / options.outWidth, 0.75f, 1.3333334f));
            View view2 = (View) this.ivCover$delegate.getValue();
            if (view2 != null) {
                ViewUtilsKt.LJIIJ(iCoerceIn, view2);
            }
            LightenImageRequestBuilder lightenImageRequestBuilderLIZJ = Lighten.LIZJ(Uri.fromFile(new File(coverFilePath)));
            lightenImageRequestBuilderLIZJ.actualImageScaleType(ScaleType.CENTER_CROP);
            lightenImageRequestBuilderLIZJ.intoImageView((ImageView) this.ivCover$delegate.getValue());
            Object value = this.coverCircleBuilder$delegate.getValue();
            Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
            lightenImageRequestBuilderLIZJ.circle(((CircleOptions.Builder) value).build());
            lightenImageRequestBuilderLIZJ.display(new DummyImageDisplayListener() { // from class: X.1AIk
                @Override // com.bytedance.lighten.core.listener.ImageDisplayListener
                public final void onFailed(Uri uri, View view3, Throwable th) {
                    ImageView ivFail = this.LIZIZ.getIvFail();
                    if (ivFail != null) {
                        ViewExtensionsKt.LJIIIIZZ(ivFail);
                    }
                }

                @Override // com.bytedance.lighten.core.listener.ImageDisplayListener
                public final void onComplete(Uri uri, View view3, ImageInfo imageInfo, Animatable animatable) {
                    ImageView ivFail = this.LIZIZ.getIvFail();
                    if (ivFail != null) {
                        ViewExtensionsKt.makeGone(ivFail);
                    }
                }
            });
        }
        View rootView3 = getRootView();
        if (rootView3 != null && (textView3 = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(rootView3, R.id.cxk)) != null) {
            Aweme aweme2 = getAweme();
            if (aweme2 != null) {
                desc = aweme2.getDesc();
            } else {
                desc = null;
            }
            textView3.setText(desc);
            CharSequence text = textView3.getText();
            if (text == null || text.length() == 0) {
                i = 8;
            }
            textView3.setVisibility(i);
        }
        View rootView4 = getRootView();
        if (rootView4 != null && (textView2 = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(rootView4, R.id.user_name)) != null) {
            Aweme aweme3 = getAweme();
            if (aweme3 != null && (author = aweme3.getAuthor()) != null) {
                strLIZIZ = UserNameUtils.LIZIZ(author, "");
            }
            textView2.setText(strLIZIZ);
        }
        ((IAVPublishService) this.publishService$delegate.getValue()).addPublishCallback(this, LIZ());
    }

    @Override // com.ss.android.ugc.aweme.shortvideo.publish.PublishCallback
    public void onNoClickProgress(int i, PublishModel publishModel) {
        PublishCallback.DefaultImpls.onNoClickProgress(this, i, publishModel);
    }

    @Override // com.ss.android.ugc.aweme.shortvideo.publish.PublishCallback
    public void onStageUpdateV2(String str, float f) {
        PublishCallback.DefaultImpls.onStageUpdateV2(this, str, f);
    }

    @Override // com.ss.android.ugc.aweme.shortvideo.publish.PublishCallback
    public void onProgress(int i, PublishModel model) {
        Intrinsics.checkNotNullParameter(model, "model");
        PublishCallback.DefaultImpls.onProgress(this, i, model);
        if (this.progressView != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("updateProgress= ");
            sb.append(i);
            C105Y.LIZ(this, StringBuilderCache.release(sb));
            CircularProgressView circularProgressView = this.progressView;
            if (circularProgressView != null) {
                circularProgressView.setProgress(i);
            }
            TextView textView = this.tvProgress;
            if (textView != null) {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append(i);
                sb2.append('%');
                textView.setText(StringBuilderCache.release(sb2));
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.shortvideo.publish.PublishCallback
    public void onFinish(EndResult result, PublishModel model) {
        Intrinsics.checkNotNullParameter(result, "result");
        Intrinsics.checkNotNullParameter(model, "model");
        Fragment fragment = getPageContext().getFragment();
        if (!fragment.isDetached() && fragment.getActivity() != null) {
            PublishCallback.DefaultImpls.onFinish(this, result, model);
            IPublishRetryService iPublishRetryService = (IPublishRetryService) this.retryService$delegate.getValue();
            if (iPublishRetryService != null) {
                iPublishRetryService.dismiss(LIZ());
            }
            if ((result instanceof C519560KJb) || (result instanceof C520050KKy)) {
                InterfaceC2203121B4h dataContext = getPageContext().getDataContext();
                TypeIntrinsics.asMutableCollection(dataContext).remove(getAweme());
                C1B63 c1b63 = getPageContext().getViewContext().LIZ;
                if (c1b63 != null) {
                    c1b63.LJ();
                }
                ((C20293114Lu) this.pageVM$delegate.getValue()).h = null;
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.shortvideo.publish.PublishCallback
    @Deprecated(message = "请使用onStageUpdateV2")
    public void onStageUpdate(String str, State state, PublishModel publishModel, Object obj) {
        PublishCallback.DefaultImpls.onStageUpdate(this, str, state, publishModel, obj);
    }
}
