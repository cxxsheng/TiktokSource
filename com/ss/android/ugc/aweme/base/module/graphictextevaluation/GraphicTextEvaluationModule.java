package com.ss.android.ugc.aweme.base.module.graphictextevaluation;

import Y.ACListenerS42S0100000_4;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.Typeface;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.NinePatchDrawable;
import android.util.TypedValue;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.fragment.app.Fragment;
import com.GlobalProxyLancet;
import com.bytedance.android.anniex.utils.UnitExtKt;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.lighten.core.Lighten;
import com.bytedance.lighten.core.LightenImageRequestBuilder;
import com.bytedance.lighten.loader.SmartImageView;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.SearchCardParams;
import com.ss.android.ugc.aweme.base.card.SearchBasePresenter;
import com.ss.android.ugc.aweme.base.card.SearchBaseUIModule;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.search.LifeRateInfo;
import com.ss.android.ugc.aweme.feed.model.search.RateLevelIcon;
import com.ss.android.ugc.aweme.feed.model.search.SearchExtraStruct;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.kiwi.presenter.QIPresenter;
import com.ss.android.ugc.aweme.utils.StringExtKt;
import java.io.File;
import java.io.FileInputStream;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes15.dex */
public final class GraphicTextEvaluationModule extends SearchBaseUIModule {
    public final ViewGroup i;

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final String moduleName() {
        return "GraphicTextEvaluationModule";
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final QIPresenter presenter() {
        return new SearchBasePresenter() { // from class: X.0Y2A
            @Override // com.ss.android.ugc.aweme.base.card.SearchBasePresenter, com.ss.android.ugc.aweme.kiwi.presenter.QPresenter
            public final void onUnBind() {
                String desc;
                Aweme aweme;
                super.onUnBind();
                StringBuilder sb = StringBuilderCache.get();
                sb.append("onUnBind: model");
                SearchCardParams searchCardParams = this.h;
                if (searchCardParams != null && (aweme = searchCardParams.f8617m) != null) {
                    desc = aweme.getDesc();
                } else {
                    desc = null;
                }
                sb.append(desc);
                StringBuilderCache.release(sb);
                getView().setVisibility(8);
            }

            /* JADX WARN: Type inference failed for: r2v4, types: [X.0Y2O] */
            @Override // com.ss.android.ugc.aweme.base.card.SearchBasePresenter
            public final void Y(SearchCardParams model) {
                SearchExtraStruct searchExtraStruct;
                LifeRateInfo lifeRateInfo;
                RateLevelIcon rateLevelIcon;
                String[] uriList;
                Resources resources;
                SearchExtraStruct searchExtraStruct2;
                LifeRateInfo lifeRateInfo2;
                Intrinsics.checkNotNullParameter(model, "model");
                TextView textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getView(), R.id.w90);
                final SmartImageView smartImageView = (SmartImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getView(), R.id.w9y);
                getView().setVisibility(0);
                textView.setVisibility(8);
                smartImageView.setVisibility(8);
                final Resources resources2 = getView().getResources();
                Aweme aweme = model.f8617m;
                String rateDesc = null;
                if (aweme != null && (searchExtraStruct2 = aweme.getSearchExtraStruct()) != null && (lifeRateInfo2 = searchExtraStruct2.getLifeRateInfo()) != null) {
                    rateDesc = lifeRateInfo2.getRateDesc();
                }
                Intrinsics.checkNotNull(textView);
                if (StringExtKt.isNotNullOrEmpty(rateDesc)) {
                    textView.setVisibility(0);
                    textView.setText(rateDesc);
                    Fragment fragment = getQContext().getFragment();
                    if (fragment != null && (resources = fragment.getResources()) != null) {
                        textView.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(resources, R.color.__res_0x7f061858));
                    }
                    textView.setTypeface(Typeface.defaultFromStyle(1));
                    textView.setMaxLines(1);
                }
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(getView(), new ACListenerS42S0100000_4(this, 632));
                Intrinsics.checkNotNull(resources2);
                Intrinsics.checkNotNull(smartImageView);
                Aweme aweme2 = model.f8617m;
                if (aweme2 != null && (searchExtraStruct = aweme2.getSearchExtraStruct()) != null && (lifeRateInfo = searchExtraStruct.getLifeRateInfo()) != null && (rateLevelIcon = lifeRateInfo.getRateLevelIcon()) != null && (uriList = rateLevelIcon.getUriList()) != null && uriList.length != 0) {
                    Paint paint = new Paint();
                    paint.setTextSize(TypedValue.applyDimension(2, (int) ((textView.getTextSize() / GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics().scaledDensity) + 0.5f), resources2.getDisplayMetrics()));
                    paint.setTypeface(Typeface.create(paint.getTypeface(), 1));
                    Rect rect = new Rect();
                    paint.getTextBounds(rateDesc, 0, 1, rect);
                    final int iHeight = rect.height();
                    String str = uriList[0];
                    if (StringExtKt.isNotNullOrEmpty(str)) {
                        smartImageView.setVisibility(0);
                        UrlModel urlModel = new UrlModel();
                        urlModel.setUrlList(CollectionsKt__CollectionsKt.mutableListOf(str));
                        final ?? r2 = new C0Y2P() { // from class: X.0Y2O
                            @Override // X.C0Y2P
                            public final void onSuccess(Bitmap bitmap) {
                                Intrinsics.checkNotNullParameter(bitmap, "bitmap");
                                smartImageView.getLayoutParams().height = (int) (iHeight * 0.96d);
                                smartImageView.getLayoutParams().width = UnitExtKt.getDp2px((bitmap.getWidth() / bitmap.getHeight()) * C850710XIs.LIZLLL(r1));
                            }
                        };
                        LightenImageRequestBuilder lightenImageRequestBuilderLoad = Lighten.load(C2227308hI.LIZ(urlModel));
                        lightenImageRequestBuilderLoad.with(AppContextManager.INSTANCE.getApplicationContext());
                        lightenImageRequestBuilderLoad.bitmapConfig(Bitmap.Config.ARGB_8888);
                        lightenImageRequestBuilderLoad.download(new AbstractC542220L8f() { // from class: X.0ro5
                            @Override // com.bytedance.lighten.core.listener.ImageDownloadListener
                            public final void onFailed(Throwable th) {
                                CrashlyticsWrapper.log("BackgroundImageNinePatchUtil", "background image load fail");
                            }

                            @Override // com.bytedance.lighten.core.listener.ImageDownloadListener
                            public final void onCompleted(File file) {
                                FileInputStream fileInputStream;
                                Rect rect2 = null;
                                if (file != null) {
                                    fileInputStream = new FileInputStream(file);
                                } else {
                                    fileInputStream = null;
                                }
                                BitmapFactory.Options options = new BitmapFactory.Options();
                                options.inDensity = 480;
                                Bitmap bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_decodeStream = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_decodeStream(fileInputStream, null, options);
                                if (bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_decodeStream != null) {
                                    byte[] ninePatchChunk = bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_decodeStream.getNinePatchChunk();
                                    if (ninePatchChunk != null) {
                                        ByteBuffer byteBufferOrder = ByteBuffer.wrap(ninePatchChunk).order(ByteOrder.nativeOrder());
                                        if (byteBufferOrder.get() != 0) {
                                            byteBufferOrder.get();
                                            byteBufferOrder.get();
                                            byteBufferOrder.get();
                                            byteBufferOrder.getInt();
                                            byteBufferOrder.getInt();
                                            rect2 = new Rect();
                                            rect2.left = byteBufferOrder.getInt();
                                            rect2.right = byteBufferOrder.getInt();
                                            rect2.top = byteBufferOrder.getInt();
                                            rect2.bottom = byteBufferOrder.getInt();
                                        }
                                    }
                                    if (bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_decodeStream != null) {
                                        C0Y2P c0y2p = r2;
                                        if (c0y2p != null) {
                                            c0y2p.onSuccess(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_decodeStream);
                                        }
                                        if (bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_decodeStream.getNinePatchChunk() != null && rect2 != null) {
                                            smartImageView.setBackground(new NinePatchDrawable(resources2, bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_decodeStream, bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_decodeStream.getNinePatchChunk(), new Rect(0, 0, 0, 0), null));
                                        } else {
                                            smartImageView.setBackground(new BitmapDrawable(resources2, bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_decodeStream));
                                        }
                                    }
                                }
                            }
                        });
                    }
                }
            }
        };
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final int visibility(QModel qModel) {
        SearchExtraStruct searchExtraStruct;
        if (qModel instanceof SearchCardParams) {
            Aweme aweme = ((SearchCardParams) qModel).f8617m;
            if (aweme != null && (searchExtraStruct = aweme.getSearchExtraStruct()) != null && searchExtraStruct.enableLifeRate()) {
                return 0;
            }
            return 8;
        }
        return super.visibility(qModel);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public GraphicTextEvaluationModule(View rootView, ViewGroup viewGroup) {
        super(rootView, 0, null, null, 14);
        Intrinsics.checkNotNullParameter(rootView, "rootView");
        this.i = viewGroup;
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final View onCreateView(Context context, ViewGroup viewGroup) {
        Intrinsics.checkNotNullParameter(context, "context");
        if (this.i != null) {
            View viewInflate = LayoutInflater.from(context).inflate(R.layout.__res_0x7f0d3106, this.i);
            Intrinsics.checkNotNull(viewInflate);
            return viewInflate;
        }
        return LJIIZILJ(context, viewGroup, R.layout.__res_0x7f0d3106);
    }
}
