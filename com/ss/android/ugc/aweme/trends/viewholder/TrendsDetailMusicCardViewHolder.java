package com.ss.android.ugc.aweme.trends.viewholder;

import X.AbstractC1077990e38;
import X.C0BA4;
import X.C0G0D;
import X.C1075010dyK;
import X.C1076210e0G;
import X.C1334990kje;
import X.C1335010kjg;
import X.C1335100kjp;
import X.C1335550kkY;
import X.C1900440zRf;
import X.C2196061AqP;
import X.C2226908hE;
import X.C2227308hI;
import X.C564520LyJ;
import Y.ACListenerS4S0210000_16;
import Y.ACListenerS53S0100000_16;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.BitmapShader;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Shader;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.util.TypedValue;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.OnLifecycleEvent;
import com.GlobalProxyLancet;
import com.bytedance.dux.text.DuxTextView;
import com.bytedance.dux.tools.ViewExtensionsKt;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.ies.qcomponent.lifecycle.OwnerViewModelLazy;
import com.bytedance.ies.ugc.aweme.plugin.v2.ext.ServiceManagerExt;
import com.bytedance.lighten.core.Lighten;
import com.bytedance.lighten.core.LightenImageRequestBuilder;
import com.bytedance.lighten.core.listener.DummyImageLoadListener;
import com.bytedance.lighten.core.listener.ImageLoadListener;
import com.bytedance.lighten.loader.SmartImageView;
import com.ss.android.ugc.aweme.ByteXGenericLifecycleObserver;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.common.ab.MusicCardIconSimplify;
import com.ss.android.ugc.aweme.framework.services.ServiceManager;
import com.ss.android.ugc.aweme.initializer.AVServiceProxyImpl;
import com.ss.android.ugc.aweme.music.model.Music;
import com.ss.android.ugc.aweme.music.model.MusicAppendPlaylistStruct;
import com.ss.android.ugc.aweme.music.ui.CheckableImageView;
import com.ss.android.ugc.aweme.music.ui.EllipsizeTextView;
import com.ss.android.ugc.aweme.serviceimpl.FamiliarToolsToolsServiceImpl;
import com.ss.android.ugc.aweme.services.IExternalService;
import com.ss.android.ugc.aweme.settings.IDspMusicSettings;
import com.ss.android.ugc.aweme.shortvideo.model.MusicModel;
import com.ss.android.ugc.aweme.trends.ab.TrendsDetailCollectMusicBtnSwitch;
import com.ss.android.ugc.aweme.trends.pagedata.TrendsDetailActivityPageData;
import com.ss.android.ugc.aweme.trends.presenter.TrendsDetailHeadPresenter;
import com.ss.android.ugc.aweme.trends.viewModel.TrendsDetailAppendPlaylistViewModel;
import com.ss.android.ugc.aweme.trends.viewModel.TrendsDetailPlayState;
import com.ss.android.ugc.aweme.trends.viewModel.TrendsDetailViewModel;
import com.ss.android.ugc.aweme.trends.viewholder.TrendsDetailMusicCardViewHolder;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.ugc.aweme.TrendsInfo;
import java.util.List;
import kotlin.jvm.internal.ALambdaS501S0200000_28;
import kotlin.jvm.internal.ALambdaS859S0100000_28;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.math.MathKt__MathJVMKt;
import kotlin.text.StringsKt__StringsJVMKt;
import kotlin.text.StringsKt__StringsKt;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;

/* loaded from: classes22.dex */
public final class TrendsDetailMusicCardViewHolder extends TrendsDetailBaseViewHolder<C1334990kje> implements ByteXGenericLifecycleObserver {
    public final DuxTextView A;
    public final ImageView B;
    public final LinearLayout C;
    public final LinearLayout D;
    public final CheckableImageView E;
    public final DmtTextView F;
    public final View G;
    public final OwnerViewModelLazy H;
    public final TrendsDetailHeadPresenter i;
    public final OwnerViewModelLazy j;
    public final ViewGroup k;
    public final SmartImageView l;

    /* renamed from: m, reason: collision with root package name */
    public final SmartImageView f13656m;
    public final ImageView n;
    public final ImageView o;
    public final ViewGroup p;
    public final ViewGroup q;
    public final EllipsizeTextView r;
    public final View s;

    /* renamed from: t, reason: collision with root package name */
    public final View f13657t;
    public final FrameLayout u;
    public final CheckableImageView v;
    public final DmtTextView w;
    public final ViewGroup x;
    public final DmtTextView y;
    public final ImageView z;

    @Override // androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        if (event == Lifecycle.Event.ON_CREATE) {
            onCreate();
        } else if (event == Lifecycle.Event.ON_DESTROY) {
            onDestroy();
        }
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_CREATE)
    public final void onCreate() {
        EventBusWrapper.register(this);
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_DESTROY)
    public final void onDestroy() {
        EventBusWrapper.unregister(this);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final TrendsDetailActivityPageData q2() {
        return (TrendsDetailActivityPageData) this.c.LIZ;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final C1335010kjg r2() {
        C1334990kje c1334990kje = (C1334990kje) this.g;
        if (c1334990kje != null) {
            return c1334990kje.LIZ;
        }
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:167:0x02ab  */
    @Override // com.ss.android.ugc.aweme.trends.viewholder.TrendsDetailBaseViewHolder, X.AbstractC1078560e43
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void i2() throws android.content.res.Resources.NotFoundException {
        /*
            Method dump skipped, instructions count: 1153
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.trends.viewholder.TrendsDetailMusicCardViewHolder.i2():void");
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.ss.android.ugc.aweme.trends.viewholder.TrendsDetailBaseViewHolder
    public final void k2(List<AbstractC1077990e38<C1334990kje>> list) {
        Intrinsics.checkNotNullParameter(list, "list");
        list.add(new C1335100kjp(this, (TrendsDetailActivityPageData) this.c.LIZ));
    }

    public final void l2(Music music) {
        String authorName;
        if (!music.isOriginMusic() ? !(!(!TextUtils.isEmpty(music.getOwnerId())) ? (authorName = music.getAuthorName()) != null : (authorName = music.getOwnerNickName()) != null) : (authorName = music.getAuthorName()) == null) {
            authorName = "";
        }
        DmtTextView dmtTextView = this.w;
        if (dmtTextView != null) {
            dmtTextView.setText(authorName);
        }
        DmtTextView dmtTextView2 = this.w;
        if (dmtTextView2 != null) {
            dmtTextView2.requestLayout();
        }
    }

    public final void m2(Music music) throws Resources.NotFoundException {
        final C2226908hE c2226908hELIZ;
        List<String> urlList;
        UrlModel coverMedium = music.getCoverMedium();
        if (coverMedium == null) {
            return;
        }
        final int dimensionPixelSize = this.itemView.getContext().getResources().getDimensionPixelSize(R.dimen.__res_0x7f070aeb);
        final long jCurrentTimeMillis = System.currentTimeMillis();
        String uri = coverMedium.getUri();
        if (uri != null && uri.length() != 0 && (urlList = coverMedium.getUrlList()) != null && !urlList.isEmpty()) {
            c2226908hELIZ = C2227308hI.LIZ(music.getCoverMedium());
        } else {
            c2226908hELIZ = C2227308hI.LIZ(music.getCoverThumb());
        }
        if (music.maskCover == 1) {
            LightenImageRequestBuilder lightenImageRequestBuilderLoad = Lighten.load(c2226908hELIZ);
            lightenImageRequestBuilderLoad.LIZLLL(new int[]{dimensionPixelSize, dimensionPixelSize});
            lightenImageRequestBuilderLoad.with(this.itemView.getContext());
            lightenImageRequestBuilderLoad.loadBitmap(new DummyImageLoadListener() { // from class: X.0kpH
                @Override // com.bytedance.lighten.core.listener.ImageLoadListener
                public final void onFailed(Throwable th) {
                    this.a.t2(c2226908hELIZ, dimensionPixelSize, jCurrentTimeMillis);
                }

                @Override // com.bytedance.lighten.core.listener.ImageLoadListener
                public final void onCompleted(Bitmap bitmap) {
                    if (bitmap == null) {
                        return;
                    }
                    this.a.getClass();
                    int iRoundToInt = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 47, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
                    Bitmap bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createScaledBitmap = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_createScaledBitmap(bitmap, iRoundToInt, iRoundToInt, true);
                    Intrinsics.checkNotNullExpressionValue(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createScaledBitmap, "createScaledBitmap(...)");
                    Bitmap bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap(iRoundToInt, iRoundToInt, Bitmap.Config.ARGB_8888);
                    Intrinsics.checkNotNullExpressionValue(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap, "createBitmap(...)");
                    Canvas canvas = new Canvas(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap);
                    Paint paint = new Paint();
                    paint.setAntiAlias(true);
                    Shader.TileMode tileMode = Shader.TileMode.CLAMP;
                    paint.setShader(new BitmapShader(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createScaledBitmap, tileMode, tileMode));
                    float f = iRoundToInt / 2;
                    canvas.drawCircle(f, f, f, paint);
                    Drawable drawableLIZ = C2293861Ejl.LIZ(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap);
                    if (drawableLIZ == null) {
                        return;
                    }
                    SmartImageView smartImageView = this.a.f13656m;
                    if (smartImageView != null) {
                        smartImageView.setVisibility(0);
                    }
                    SmartImageView smartImageView2 = this.a.f13656m;
                    if (smartImageView2 != null) {
                        smartImageView2.setPlaceholderImage(drawableLIZ);
                    }
                    AVServiceProxyImpl.createIAVServiceProxybyMonsterPlugin(false).getStoryPublishService().getClass();
                    FamiliarToolsToolsServiceImpl.LJIIIZ().LJFF();
                    int iLJI = C2255171D8m.LIZ.LJI(bitmap);
                    TrendsDetailMusicCardViewHolder trendsDetailMusicCardViewHolder = this.a;
                    GradientDrawable gradientDrawable = new GradientDrawable();
                    gradientDrawable.setGradientType(0);
                    gradientDrawable.setColor(iLJI);
                    gradientDrawable.setOrientation(GradientDrawable.Orientation.TOP_BOTTOM);
                    gradientDrawable.setShape(0);
                    gradientDrawable.setCornerRadius(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 12, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
                    SmartImageView smartImageView3 = trendsDetailMusicCardViewHolder.l;
                    if (smartImageView3 != null) {
                        smartImageView3.setPlaceholderImage(gradientDrawable);
                    }
                }
            });
            return;
        }
        t2(c2226908hELIZ, dimensionPixelSize, jCurrentTimeMillis);
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public final void onMusicCollectEvent(C1335550kkY c1335550kkY) {
        MusicModel musicModel;
        String musicId;
        C1335010kjg c1335010kjgR2;
        Music music;
        String mid;
        if (c1335550kkY != null && (musicModel = c1335550kkY.LIZIZ) != null && (musicId = musicModel.getMusicId()) != null && (c1335010kjgR2 = r2()) != null && (music = c1335010kjgR2.LIZ) != null && (mid = music.getMid()) != null && Intrinsics.areEqual(mid, musicId)) {
            boolean z = false;
            if (c1335550kkY.LIZIZ.getCollectionType() == MusicModel.CollectionType.COLLECTED) {
                music.setCollectStatus(1);
            } else {
                music.setCollectStatus(0);
            }
            if (c1335550kkY.LIZ == 1) {
                z = true;
            }
            p2(Boolean.valueOf(z));
        }
    }

    public final void p2(Boolean bool) {
        if (TrendsDetailCollectMusicBtnSwitch.LIZ()) {
            if (Intrinsics.areEqual(bool, Boolean.TRUE)) {
                CheckableImageView checkableImageView = this.E;
                if (checkableImageView != null) {
                    checkableImageView.setActualImageResource(R.drawable.__res_0x7f08294d);
                }
                DmtTextView dmtTextView = this.F;
                if (dmtTextView != null) {
                    dmtTextView.setText("已收藏");
                    return;
                }
                return;
            }
            CheckableImageView checkableImageView2 = this.E;
            if (checkableImageView2 != null) {
                checkableImageView2.setActualImageResource(R.drawable.__res_0x7f08294c);
            }
            DmtTextView dmtTextView2 = this.F;
            if (dmtTextView2 == null) {
                return;
            }
            dmtTextView2.setText("收藏原声");
            return;
        }
        if (Intrinsics.areEqual(bool, Boolean.TRUE)) {
            CheckableImageView checkableImageView3 = this.v;
            if (checkableImageView3 == null) {
                return;
            }
            checkableImageView3.setActualImageResource(R.drawable.__res_0x7f08294d);
            return;
        }
        CheckableImageView checkableImageView4 = this.v;
        if (checkableImageView4 == null) {
            return;
        }
        checkableImageView4.setActualImageResource(R.drawable.__res_0x7f08294c);
    }

    /* JADX WARN: Removed duplicated region for block: B:99:0x023f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void s2(com.ss.android.ugc.aweme.music.model.Music r17) {
        /*
            Method dump skipped, instructions count: 583
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.trends.viewholder.TrendsDetailMusicCardViewHolder.s2(com.ss.android.ugc.aweme.music.model.Music):void");
    }

    public final void v2(Music music, boolean z) {
        Boolean boolValueOf;
        View view = this.s;
        if (view != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view, new ACListenerS4S0210000_16(this, music, z, 1));
        }
        View view2 = this.f13657t;
        if (view2 != null) {
            ViewExtensionsKt.makeGone(view2);
        }
        TrendsInfo trendsInfo = q2().getTrendsInfo();
        if (trendsInfo != null) {
            boolValueOf = Boolean.valueOf(trendsInfo.musicBanClick);
        } else {
            boolValueOf = null;
        }
        if (C0G0D.LIZLLL(boolValueOf)) {
            if (z) {
                View view3 = this.f13657t;
                if (view3 != null) {
                    ViewExtensionsKt.LJIIIIZZ(view3);
                    return;
                }
                return;
            }
            View view4 = this.s;
            if (view4 == null) {
                return;
            }
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view4, null);
        }
    }

    public final void o2(Music music, boolean z) {
        String string;
        String strLJIIJJI;
        C2196061AqP c2196061AqPLJFF;
        EllipsizeTextView ellipsizeTextView = this.r;
        if (ellipsizeTextView != null) {
            ellipsizeTextView.setFinalKeepTextSize(0);
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
            if (music.isOriginMusic()) {
                String musicName = music.getMusicName();
                if (musicName != null) {
                    spannableStringBuilder.append((CharSequence) musicName);
                }
                string = spannableStringBuilder.toString();
                Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
            } else {
                boolean z2 = !TextUtils.isEmpty(music.getOwnerId());
                if (z2) {
                    String musicName2 = music.getMusicName();
                    if (musicName2 == null) {
                        musicName2 = "";
                    }
                    if (!TextUtils.isEmpty(musicName2)) {
                        if (StringsKt__StringsJVMKt.startsWith$default(musicName2, "@", false, 2, null)) {
                            musicName2 = musicName2.substring(1);
                            Intrinsics.checkNotNullExpressionValue(musicName2, "substring(...)");
                        }
                        spannableStringBuilder.append((CharSequence) musicName2);
                    }
                } else {
                    String musicName3 = music.getMusicName();
                    if (musicName3 != null) {
                        spannableStringBuilder.append((CharSequence) musicName3);
                    }
                }
                string = spannableStringBuilder.toString();
                Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
                ServiceManager serviceManager = ServiceManager.get();
                Intrinsics.checkNotNullExpressionValue(serviceManager, "get(...)");
                IDspMusicSettings iDspMusicSettings = (IDspMusicSettings) ServiceManagerExt.getOrNull(serviceManager, Reflection.getOrCreateKotlinClass(IDspMusicSettings.class));
                if (iDspMusicSettings == null || (c2196061AqPLJFF = iDspMusicSettings.LJFF()) == null || (strLJIIJJI = c2196061AqPLJFF.LJIIJJI()) == null) {
                    strLJIIJJI = "创作的原声";
                }
                if (z2 && StringsKt__StringsKt.endsWith$default((CharSequence) spannableStringBuilder, (CharSequence) strLJIIJJI, false, 2, (Object) null)) {
                    ellipsizeTextView.setFinalKeepTextSize(strLJIIJJI.length());
                }
            }
            ellipsizeTextView.setText(spannableStringBuilder);
            ellipsizeTextView.setContentDescription(string);
            v2(music, z);
            ellipsizeTextView.requestLayout();
        }
    }

    public final void t2(C2226908hE c2226908hE, int i, final long j) {
        SmartImageView smartImageView = this.f13656m;
        if (smartImageView != null) {
            smartImageView.setVisibility(4);
        }
        if (this.l != null) {
            LightenImageRequestBuilder lightenImageRequestBuilderLoad = Lighten.load(c2226908hE);
            lightenImageRequestBuilderLoad.LIZLLL(new int[]{i, i});
            lightenImageRequestBuilderLoad.loadBitmap(new ImageLoadListener(j) { // from class: X.0kka
                @Override // com.bytedance.lighten.core.listener.ImageLoadListener
                public final void onCanceled() {
                }

                @Override // com.bytedance.lighten.core.listener.ImageLoadListener
                public final void onProgress(float f) {
                }

                @Override // com.bytedance.lighten.core.listener.ImageLoadListener
                public final void onFailed(Throwable th) {
                    System.currentTimeMillis();
                }

                @Override // com.bytedance.lighten.core.listener.ImageLoadListener
                public final void onCompleted(Bitmap bitmap) {
                    C1275970jCS.LIZ(bitmap);
                    if (bitmap != null) {
                        TrendsDetailMusicCardViewHolder trendsDetailMusicCardViewHolder = this.a;
                        SmartImageView smartImageView2 = trendsDetailMusicCardViewHolder.l;
                        if (smartImageView2 != null) {
                            SmartImageView smartImageView3 = trendsDetailMusicCardViewHolder.l;
                            Intrinsics.checkNotNull(smartImageView3);
                            smartImageView2.setPlaceholderImage(new BitmapDrawable(smartImageView3.getResources(), bitmap));
                        }
                        System.currentTimeMillis();
                    }
                }
            });
        }
    }

    public final void u2(boolean z, boolean z2, MusicAppendPlaylistStruct musicAppendPlaylistStruct) {
        String strLJFF;
        String strLJFF2;
        DuxTextView duxTextView = this.A;
        if (duxTextView != null) {
            duxTextView.setVisibility(0);
        }
        if (z) {
            ImageView imageView = this.z;
            if (imageView != null) {
                imageView.setVisibility(8);
            }
            ImageView imageView2 = this.B;
            if (imageView2 != null) {
                imageView2.setVisibility(0);
            }
            DuxTextView duxTextView2 = this.A;
            if (duxTextView2 != null) {
                if (musicAppendPlaylistStruct == null || (strLJFF2 = musicAppendPlaylistStruct.getAppendAfterBtnText()) == null) {
                    strLJFF2 = C1900440zRf.LJFF(R.string.__res_0x7f118d52);
                }
                duxTextView2.setText(strLJFF2);
                return;
            }
            return;
        }
        ImageView imageView3 = this.z;
        if (imageView3 != null) {
            imageView3.setVisibility(0);
        }
        ImageView imageView4 = this.B;
        if (imageView4 != null) {
            imageView4.setVisibility(8);
        }
        DuxTextView duxTextView3 = this.A;
        if (duxTextView3 == null) {
            return;
        }
        if (z2 || musicAppendPlaylistStruct == null || (strLJFF = musicAppendPlaylistStruct.getAppendBeforeBtnText()) == null) {
            strLJFF = C1900440zRf.LJFF(R.string.__res_0x7f118d53);
        }
        duxTextView3.setText(strLJFF);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TrendsDetailMusicCardViewHolder(View itemView, C1075010dyK<TrendsDetailActivityPageData> vhContext, TrendsDetailHeadPresenter trendsDetailHeadPresenter) {
        MutableLiveData<TrendsDetailPlayState> mutableLiveData;
        super(itemView, vhContext);
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        Intrinsics.checkNotNullParameter(vhContext, "vhContext");
        this.i = trendsDetailHeadPresenter;
        this.j = new OwnerViewModelLazy(Reflection.getOrCreateKotlinClass(TrendsDetailViewModel.class), new ALambdaS859S0100000_28(this, 1010), null);
        ViewGroup viewGroup = (ViewGroup) h2(R.id._06w_res_0x7f0ab0a4);
        this.k = viewGroup;
        this.l = (SmartImageView) h2(R.id._06__res_0x7f0ab0b5);
        this.f13656m = (SmartImageView) h2(R.id._06__res_0x7f0ab0b4);
        ImageView imageView = (ImageView) h2(R.id._07a_res_0x7f0ab0b6);
        this.n = imageView;
        this.o = (ImageView) h2(R.id.rrv);
        this.p = (ViewGroup) h2(R.id.rpz);
        ViewGroup viewGroup2 = (ViewGroup) h2(R.id.rs1);
        this.q = viewGroup2;
        this.r = (EllipsizeTextView) h2(R.id.rsj);
        View viewH2 = h2(R.id.rsm);
        this.s = viewH2;
        View viewH22 = h2(R.id.ru1);
        this.f13657t = viewH22;
        FrameLayout frameLayout = (FrameLayout) h2(R.id.d6p);
        this.u = frameLayout;
        this.v = (CheckableImageView) h2(R.id.rqf);
        this.w = (DmtTextView) h2(R.id.rq__res_0x7f0a7551);
        ViewGroup viewGroup3 = (ViewGroup) h2(R.id.rrn);
        this.x = viewGroup3;
        this.y = (DmtTextView) h2(R.id.rrp);
        this.z = (ImageView) h2(R.id.m_s);
        this.A = (DuxTextView) h2(R.id._2p5_res_0x7f0aba95);
        this.B = (ImageView) h2(R.id.m_t);
        this.C = (LinearLayout) h2(R.id.rq8);
        LinearLayout linearLayout = (LinearLayout) h2(R.id.rqg);
        this.D = linearLayout;
        this.E = (CheckableImageView) h2(R.id.rqh);
        this.F = (DmtTextView) h2(R.id.rqi);
        this.G = h2(R.id._06__res_0x7f0ab0b3);
        this.H = new OwnerViewModelLazy(Reflection.getOrCreateKotlinClass(TrendsDetailAppendPlaylistViewModel.class), new ALambdaS859S0100000_28(this, 1009), null);
        C1076210e0G.LIZ(this).getLifecycle().addObserver(this);
        C564520LyJ.LIZ(viewGroup3);
        IExternalService.Companion companion = IExternalService.Companion;
        if (IExternalService.Companion.getOrDefault$default(companion, null, 1, null).abTestService().enableFontScaleModeOutCamera() && viewGroup2 != null) {
            IExternalService.Companion.getOrDefault$default(companion, null, 1, null).abTestService().zoomView(viewGroup2, false);
        }
        if (TrendsDetailCollectMusicBtnSwitch.LIZ()) {
            if (frameLayout != null) {
                frameLayout.setVisibility(8);
            }
            if (linearLayout != null) {
                linearLayout.setVisibility(0);
            }
        } else {
            if (frameLayout != null) {
                frameLayout.setVisibility(0);
            }
            if (linearLayout != null) {
                linearLayout.setVisibility(8);
            }
        }
        if (viewH2 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewH2, new ACListenerS53S0100000_16(this, 134));
        }
        if (imageView != null) {
            imageView.clearAnimation();
            imageView.setImageResource(R.drawable.__res_0x7f082950);
            imageView.setContentDescription("播放");
        }
        if (viewGroup != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewGroup, new ACListenerS53S0100000_16(this, 135));
        }
        if (trendsDetailHeadPresenter != null && (mutableLiveData = trendsDetailHeadPresenter.LIZLLL) != null) {
            mutableLiveData.observe(C1076210e0G.LIZ(this), new C0BA4(new ALambdaS501S0200000_28(this, itemView, 107)));
        }
        if (MusicCardIconSimplify.LIZ() && viewH22 != null) {
            viewH22.setBackground(null);
        }
    }
}
