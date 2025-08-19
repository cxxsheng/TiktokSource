package com.ss.android.ugc.aweme.music.v2.header;

import X.C06RF;
import X.C0FU9;
import X.C1336800kmZ;
import X.C1336870kmg;
import X.C2226908hE;
import X.C2227308hI;
import X.C318990CVq;
import Y.ACListenerS1S0210000_3;
import Y.ACListenerS40S0200000_28;
import Y.ACListenerS41S0100000_3;
import android.animation.ObjectAnimator;
import android.graphics.Bitmap;
import android.graphics.BitmapShader;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Shader;
import android.graphics.drawable.Animatable;
import android.net.Uri;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.util.TypedValue;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.AccelerateDecelerateInterpolator;
import android.view.animation.LinearInterpolator;
import android.widget.ImageView;
import android.widget.LinearLayout;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.OnLifecycleEvent;
import com.GlobalProxyLancet;
import com.bytedance.android.ug.UGFileUtilsKt;
import com.bytedance.dux.image.DuxImageView;
import com.bytedance.dux.text.DuxTextView;
import com.bytedance.lighten.core.ImageInfo;
import com.bytedance.lighten.core.Lighten;
import com.bytedance.lighten.core.LightenImageRequestBuilder;
import com.bytedance.lighten.core.listener.DummyImageLoadListener;
import com.bytedance.lighten.core.listener.ImageDisplayListener;
import com.bytedance.lighten.loader.SmartImageView;
import com.ss.android.ugc.aweme.ByteXGenericLifecycleObserver;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.common.MobClick;
import com.ss.android.ugc.aweme.common.MobClickHelper;
import com.ss.android.ugc.aweme.common.ab.MusicCardIconSimplify;
import com.ss.android.ugc.aweme.dsp.DspBaseHelper;
import com.ss.android.ugc.aweme.dsp.settings.DspMusicSettings;
import com.ss.android.ugc.aweme.i18n.NumberFormatWithSpace;
import com.ss.android.ugc.aweme.initializer.AVServiceProxyImpl;
import com.ss.android.ugc.aweme.music.ab.MusicMultiCardStyle;
import com.ss.android.ugc.aweme.music.model.ClipMaterialInfo;
import com.ss.android.ugc.aweme.music.model.IMusicDetail;
import com.ss.android.ugc.aweme.music.model.Music;
import com.ss.android.ugc.aweme.music.model.MusicDecorateTagStruct;
import com.ss.android.ugc.aweme.music.pagedata.MusicDetailFragmentData;
import com.ss.android.ugc.aweme.music.ui.EllipsizeTextView;
import com.ss.android.ugc.aweme.music.utils.MusicDetailUseLunaInOtherAp;
import com.ss.android.ugc.aweme.music.v2.ab.MusicDetailPageStyleOptimized;
import com.ss.android.ugc.aweme.music.v2.header.LunaMusicDetailHeadMainMusicView;
import com.ss.android.ugc.aweme.serviceimpl.FamiliarToolsToolsServiceImpl;
import com.ss.android.ugc.aweme.utils.ViewExtensionFunctionsKt;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS251S0300000_28;
import kotlin.jvm.internal.ALambdaS859S0100000_28;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;
import kotlin.text.StringsKt__StringsJVMKt;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes22.dex */
public final class LunaMusicDetailHeadMainMusicView implements ByteXGenericLifecycleObserver {
    public View A;
    public DuxImageView B;
    public ObjectAnimator C;
    public float D;
    public final boolean E;
    public C318990CVq F;
    public final Lazy G;
    public IMusicDetail H;
    public final FragmentActivity a;
    public final MusicDetailFragmentData b;
    public C06RF c;
    public ImageView d;
    public EllipsizeTextView e;
    public View f;
    public ConstraintLayout g;
    public SmartImageView h;
    public SmartImageView i;
    public DuxImageView j;
    public ImageView k;
    public DuxTextView l;

    /* renamed from: m, reason: collision with root package name */
    public LinearLayout f11413m;
    public DuxTextView n;
    public DuxImageView o;
    public DuxTextView p;
    public View q;
    public View r;
    public DuxTextView s;

    /* renamed from: t, reason: collision with root package name */
    public LinearLayout f11414t;
    public View u;
    public DuxTextView v;
    public View w;
    public ViewGroup x;
    public ViewGroup y;
    public ViewGroup z;

    @Override // androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        if (event == Lifecycle.Event.ON_DESTROY) {
            onActivityDestroy();
        }
    }

    public final int LJI() {
        return ((Number) this.G.getValue()).intValue();
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_DESTROY)
    public final void onActivityDestroy() {
        if (!MusicDetailPageStyleOptimized.LIZ()) {
            return;
        }
        this.a.getLifecycle().removeObserver(this);
        View view = this.A;
        if (view != null) {
            view.clearAnimation();
        }
        DuxImageView duxImageView = this.B;
        if (duxImageView != null) {
            duxImageView.clearAnimation();
        }
        ObjectAnimator objectAnimator = this.C;
        if (objectAnimator != null) {
            objectAnimator.cancel();
        }
        this.C = null;
    }

    public final void LIZJ() {
        ViewGroup.LayoutParams layoutParams;
        if (!MusicDetailPageStyleOptimized.LIZLLL() && this.E) {
            if (MusicDetailPageStyleOptimized.LJ()) {
                ImageView imageView = this.d;
                if (imageView != null) {
                    imageView.setVisibility(0);
                }
                View view = this.A;
                if (view != null) {
                    float f = 4;
                    ViewExtensionFunctionsKt.setMargin(view, MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), 0, 0);
                }
                ConstraintLayout constraintLayout = this.g;
                if (constraintLayout != null && (layoutParams = constraintLayout.getLayoutParams()) != null) {
                    layoutParams.width = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 138, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
                    layoutParams.height = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 112, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
                    return;
                }
                return;
            }
            ImageView imageView2 = this.d;
            if (imageView2 == null) {
                return;
            }
            imageView2.setVisibility(8);
            return;
        }
        if (MusicCardIconSimplify.LIZ()) {
            ImageView imageView3 = this.d;
            if (imageView3 == null) {
                return;
            }
            imageView3.setVisibility(8);
            return;
        }
        ImageView imageView4 = this.d;
        if (imageView4 == null) {
            return;
        }
        imageView4.setVisibility(0);
    }

    public final void LIZIZ(Music music) {
        DuxImageView duxImageView = this.o;
        if (duxImageView == null) {
            return;
        }
        duxImageView.setVisibility(8);
        MusicDecorateTagStruct musicDecorateTagStruct = music.musicDecorateTag;
        if (musicDecorateTagStruct == null) {
            return;
        }
        DspBaseHelper.LJIIJ().LJIIIZ();
        C0FU9.LIZ.LIZ(musicDecorateTagStruct, new ALambdaS251S0300000_28(duxImageView, this, music, 15));
    }

    public final void LIZ(Music music) {
        String authorName;
        LinearLayout linearLayout;
        DuxTextView duxTextView;
        if (!music.isOriginMusic() ? !(!(!TextUtils.isEmpty(music.getOwnerId())) ? (authorName = music.getAuthorName()) != null : (authorName = music.getOwnerNickName()) != null) : (authorName = music.getAuthorName()) == null) {
            authorName = "";
        }
        DuxTextView duxTextView2 = this.n;
        if (duxTextView2 != null) {
            duxTextView2.setText(authorName);
        }
        if (MusicDetailPageStyleOptimized.LIZLLL() && (duxTextView = this.n) != null) {
            duxTextView.requestLayout();
        }
        if (MusicDetailPageStyleOptimized.LIZLLL() && (linearLayout = this.f11413m) != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(linearLayout, new ACListenerS41S0100000_3(this, 368));
        }
        LIZIZ(music);
    }

    public final void LJFF(long j) {
        DuxImageView duxImageView;
        DuxTextView duxTextView;
        View view;
        ClipMaterialInfo clipMaterialInfoLJJJJ;
        DuxTextView duxTextView2 = this.p;
        if (duxTextView2 != null) {
            duxTextView2.setVisibility(8);
        }
        View view2 = this.q;
        if (view2 != null) {
            view2.setVisibility(8);
        }
        View view3 = this.r;
        if (view3 != null) {
            view3.setVisibility(8);
        }
        Lazy lazy = MusicMultiCardStyle.LIZ;
        if ((MusicMultiCardStyle.LIZLLL(this.b) || C1336870kmg.LIZIZ(this.b)) && (duxImageView = this.o) != null && duxImageView.getVisibility() == 0) {
            return;
        }
        IMusicDetail iMusicDetail = this.H;
        if (iMusicDetail != null && (clipMaterialInfoLJJJJ = iMusicDetail.LJJJJ()) != null) {
            j = clipMaterialInfoLJJJJ.getUseCount();
        }
        DuxTextView duxTextView3 = this.p;
        if (duxTextView3 != null && j > 0) {
            duxTextView3.setVisibility(0);
            View view4 = this.r;
            if (view4 != null) {
                view4.setVisibility(0);
            }
            duxTextView3.setText(duxTextView3.getResources().getString(R.string.__res_0x7f1166a5, NumberFormatWithSpace.getDisplayCount2(j)));
            if ((MusicMultiCardStyle.LIZLLL(this.b) || C1336870kmg.LIZIZ(this.b)) && (duxTextView = this.n) != null && duxTextView.getVisibility() == 0 && (view = this.q) != null) {
                view.setVisibility(0);
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:55:0x008c A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:56:0x008d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final X.C2226908hE LJII(com.ss.android.ugc.aweme.music.model.Music r6) {
        /*
            r5 = this;
            r2 = 0
            if (r6 != 0) goto L4
            return r2
        L4:
            com.ss.android.ugc.aweme.music.model.MusicDiversion r0 = r6.musicDiversion
            r4 = 1
            if (r0 == 0) goto L4e
            r3 = 1
            boolean r0 = r0.getDiversionDataShowInHead()
            if (r0 != r4) goto L4f
            r1 = 1
        L11:
            boolean r0 = com.ss.android.ugc.aweme.music.utils.MusicDetailUseLunaInOtherAp.LIZ()
            if (r0 == 0) goto L67
            if (r3 == 0) goto L67
            if (r1 == 0) goto L67
            com.ss.android.ugc.aweme.music.model.MusicDiversion r0 = r6.musicDiversion
            if (r0 == 0) goto L4d
            boolean r0 = r0.isSameMusic()
            if (r0 != r4) goto L5a
            com.ss.android.ugc.aweme.base.model.UrlModel r1 = r6.getCoverMedium()
            if (r1 == 0) goto L51
            java.lang.String r0 = r1.getUri()
            if (r0 == 0) goto L51
            int r0 = r0.length()
            if (r0 == 0) goto L51
            if (r1 == 0) goto L51
            java.util.List r0 = r1.getUrlList()
            if (r0 == 0) goto L51
            boolean r0 = r0.isEmpty()
            if (r0 != 0) goto L51
            com.ss.android.ugc.aweme.base.model.UrlModel r0 = r6.getCoverMedium()
            X.08hE r2 = X.C2227308hI.LIZ(r0)
        L4d:
            return r2
        L4e:
            r3 = 0
        L4f:
            r1 = 0
            goto L11
        L51:
            com.ss.android.ugc.aweme.base.model.UrlModel r0 = r6.getCoverThumb()
            X.08hE r2 = X.C2227308hI.LIZ(r0)
            return r2
        L5a:
            com.ss.android.ugc.aweme.music.model.MusicDiversion r0 = r6.musicDiversion
            if (r0 == 0) goto L62
            com.ss.android.ugc.aweme.base.model.UrlModel r2 = r0.getCoverMedium()
        L62:
            X.08hE r2 = X.C2227308hI.LIZ(r2)
            return r2
        L67:
            com.ss.android.ugc.aweme.music.model.IMusicDetail r0 = r5.H
            if (r0 == 0) goto L86
            com.ss.ugc.aweme.UnifiedMusicGroupStruct r0 = r0.LJJI()
            if (r0 == 0) goto L86
            com.ss.android.ugc.aweme.base.model.UrlModel r0 = r0.mediumCoverUrl
            if (r0 == 0) goto L86
            com.ss.android.ugc.aweme.music.model.IMusicDetail r0 = r5.H
            if (r0 == 0) goto L81
            com.ss.ugc.aweme.UnifiedMusicGroupStruct r0 = r0.LJJI()
            if (r0 == 0) goto L81
            com.ss.android.ugc.aweme.base.model.UrlModel r2 = r0.mediumCoverUrl
        L81:
            X.08hE r2 = X.C2227308hI.LIZ(r2)
            return r2
        L86:
            com.ss.android.ugc.aweme.base.model.UrlModel r1 = r6.getCoverMedium()
            if (r1 != 0) goto L8d
            return r2
        L8d:
            java.lang.String r0 = r1.getUri()
            if (r0 == 0) goto Lae
            int r0 = r0.length()
            if (r0 == 0) goto Lae
            java.util.List r0 = r1.getUrlList()
            if (r0 == 0) goto Lae
            boolean r0 = r0.isEmpty()
            if (r0 != 0) goto Lae
            com.ss.android.ugc.aweme.base.model.UrlModel r0 = r6.getCoverMedium()
            X.08hE r2 = X.C2227308hI.LIZ(r0)
            return r2
        Lae:
            com.ss.android.ugc.aweme.base.model.UrlModel r0 = r6.getCoverThumb()
            X.08hE r2 = X.C2227308hI.LIZ(r0)
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.music.v2.header.LunaMusicDetailHeadMainMusicView.LJII(com.ss.android.ugc.aweme.music.model.Music):X.08hE");
    }

    public final void LJIIIZ(boolean z) {
        float rotation;
        if (z) {
            ObjectAnimator objectAnimator = this.C;
            if (objectAnimator == null) {
                View view = this.A;
                float f = this.D;
                ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(view, "rotation", f, f + 360.0f);
                objectAnimatorOfFloat.setDuration(15000L);
                objectAnimatorOfFloat.setRepeatCount(-1);
                objectAnimatorOfFloat.setInterpolator(new LinearInterpolator());
                objectAnimatorOfFloat.start();
                this.C = objectAnimatorOfFloat;
            } else {
                objectAnimator.resume();
            }
            ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(this.B, "rotation", -57.0f, -37.0f);
            if (objectAnimatorOfFloat2 != null) {
                objectAnimatorOfFloat2.setDuration(350L);
                objectAnimatorOfFloat2.setInterpolator(new AccelerateDecelerateInterpolator());
                objectAnimatorOfFloat2.start();
                return;
            }
            return;
        }
        ObjectAnimator objectAnimator2 = this.C;
        if (objectAnimator2 == null || !objectAnimator2.isRunning()) {
            return;
        }
        ObjectAnimator objectAnimator3 = this.C;
        if (objectAnimator3 != null) {
            objectAnimator3.pause();
        }
        View view2 = this.A;
        if (view2 != null) {
            rotation = view2.getRotation();
        } else {
            rotation = 0.0f;
        }
        this.D = rotation;
        ObjectAnimator objectAnimatorOfFloat3 = ObjectAnimator.ofFloat(this.B, "rotation", -37.0f, -57.0f);
        if (objectAnimatorOfFloat3 == null) {
            return;
        }
        objectAnimatorOfFloat3.setDuration(350L);
        objectAnimatorOfFloat3.setInterpolator(new AccelerateDecelerateInterpolator());
        objectAnimatorOfFloat3.start();
    }

    public LunaMusicDetailHeadMainMusicView(FragmentActivity activity, MusicDetailFragmentData pageData) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(pageData, "pageData");
        this.a = activity;
        this.b = pageData;
        this.E = C1336800kmZ.LJI(pageData);
        if (MusicDetailPageStyleOptimized.LIZ()) {
            activity.getLifecycle().addObserver(this);
        }
        this.G = LazyKt__LazyJVMKt.lazy(new ALambdaS859S0100000_28(this, 448));
    }

    public final void LIZLLL(Music music, final boolean z) {
        final C2226908hE c2226908hELIZ;
        List<String> urlList;
        UrlModel coverMedium = music.getCoverMedium();
        if (coverMedium == null) {
            return;
        }
        final int iLJI = LJI();
        final long jCurrentTimeMillis = System.currentTimeMillis();
        String uri = coverMedium.getUri();
        if (uri != null && uri.length() != 0 && (urlList = coverMedium.getUrlList()) != null && !urlList.isEmpty()) {
            c2226908hELIZ = C2227308hI.LIZ(music.getCoverMedium());
        } else {
            c2226908hELIZ = C2227308hI.LIZ(music.getCoverThumb());
        }
        if (music.maskCover == 1) {
            LightenImageRequestBuilder lightenImageRequestBuilderLoad = Lighten.load(c2226908hELIZ);
            lightenImageRequestBuilderLoad.LIZLLL(new int[]{iLJI, iLJI});
            lightenImageRequestBuilderLoad.with(UGFileUtilsKt.getContext());
            lightenImageRequestBuilderLoad.loadBitmap(new DummyImageLoadListener() { // from class: X.0kpG
                @Override // com.bytedance.lighten.core.listener.ImageLoadListener
                public final void onFailed(Throwable th) {
                    this.a.LJIIIIZZ(c2226908hELIZ, iLJI, z, jCurrentTimeMillis);
                }

                @Override // com.bytedance.lighten.core.listener.ImageLoadListener
                public final void onCompleted(Bitmap bitmap) {
                    if (bitmap == null) {
                        return;
                    }
                    AVServiceProxyImpl.createIAVServiceProxybyMonsterPlugin(false).getStoryPublishService().getClass();
                    FamiliarToolsToolsServiceImpl.LJIIIZ().LJFF();
                    int iLJI2 = C2255171D8m.LIZ.LJI(bitmap);
                    LunaMusicDetailHeadMainMusicView lunaMusicDetailHeadMainMusicView = this.a;
                    int iLJI3 = lunaMusicDetailHeadMainMusicView.LJI();
                    float f = iLJI3;
                    Bitmap bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap(iLJI3, iLJI3, Bitmap.Config.ARGB_8888);
                    Intrinsics.checkNotNullExpressionValue(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap, "createBitmap(...)");
                    Canvas canvas = new Canvas(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap);
                    Paint paint = new Paint();
                    paint.setAntiAlias(true);
                    paint.setColor(iLJI2);
                    float f2 = 8;
                    canvas.drawRoundRect(0.0f, 0.0f, f, f, MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f2, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f2, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), paint);
                    float fLJI = (lunaMusicDetailHeadMainMusicView.LJI() * 24.0f) / 44.0f;
                    int i = (int) fLJI;
                    Bitmap bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createScaledBitmap = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_createScaledBitmap(bitmap, i, i, true);
                    Intrinsics.checkNotNullExpressionValue(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createScaledBitmap, "createScaledBitmap(...)");
                    Bitmap bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap(i, i, Bitmap.Config.ARGB_8888);
                    Intrinsics.checkNotNullExpressionValue(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap2, "createBitmap(...)");
                    Canvas canvas2 = new Canvas(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap2);
                    Paint paint2 = new Paint();
                    paint2.setAntiAlias(true);
                    Shader.TileMode tileMode = Shader.TileMode.CLAMP;
                    paint2.setShader(new BitmapShader(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createScaledBitmap, tileMode, tileMode));
                    float f3 = 2;
                    float f4 = fLJI / f3;
                    canvas2.drawCircle(f4, f4, f4, paint2);
                    float f5 = (f - ((f * 24.0f) / 44.0f)) / f3;
                    canvas.drawBitmap(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap2, f5, f5, (Paint) null);
                    if (!lunaMusicDetailHeadMainMusicView.b.isMultiDetail() && !C1336870kmg.LIZIZ(lunaMusicDetailHeadMainMusicView.b)) {
                        SmartImageView smartImageView = lunaMusicDetailHeadMainMusicView.h;
                        if (smartImageView != null) {
                            smartImageView.setPlaceholderImage(C2293861Ejl.LIZ(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap));
                            return;
                        }
                        return;
                    }
                    SmartImageView smartImageView2 = lunaMusicDetailHeadMainMusicView.h;
                    if (smartImageView2 == null) {
                        return;
                    }
                    smartImageView2.setImageBitmap(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap);
                }
            });
            return;
        }
        LJIIIIZZ(c2226908hELIZ, iLJI, z, jCurrentTimeMillis);
    }

    public final void LJ(Music music, boolean z) {
        View view;
        String string;
        EllipsizeTextView ellipsizeTextView = this.e;
        if (ellipsizeTextView != null) {
            ellipsizeTextView.setFinalKeepTextSize(0);
            DuxTextView duxTextView = this.s;
            if (duxTextView != null) {
                duxTextView.setVisibility(8);
            }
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
                C06RF c06rf = this.c;
                if (c06rf != null && c06rf.LJIIIIZZ(music, z2)) {
                    DuxTextView duxTextView2 = this.s;
                    if (duxTextView2 != null) {
                        duxTextView2.setVisibility(0);
                    }
                    DuxTextView duxTextView3 = this.s;
                    if (duxTextView3 != null) {
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(duxTextView3, new ACListenerS40S0200000_28(this, music, 15));
                    }
                    MobClick mobClickObtain = MobClick.obtain();
                    mobClickObtain.setEventName("original_title_show");
                    mobClickObtain.setLabelName("original_music");
                    mobClickObtain.setValue(String.valueOf(music.getId()));
                    MobClickHelper.onEvent(mobClickObtain);
                }
                String strLJIIJJI = DspMusicSettings.LJIIJ().LJFF().LJIIJJI();
                if (strLJIIJJI == null) {
                    strLJIIJJI = "创作的原声";
                }
                if (z2 && StringsKt__StringsKt.endsWith$default((CharSequence) spannableStringBuilder, (CharSequence) strLJIIJJI, false, 2, (Object) null)) {
                    ellipsizeTextView.setFinalKeepTextSize(strLJIIJJI.length());
                }
            }
            ellipsizeTextView.setText(spannableStringBuilder);
            ellipsizeTextView.setContentDescription(string);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(ellipsizeTextView, new ACListenerS1S0210000_3(this, music, z, 2));
            ellipsizeTextView.requestLayout();
        }
        if (z && MusicDetailUseLunaInOtherAp.LIZ() && (view = this.f) != null) {
            view.setVisibility(0);
        }
    }

    public final void LJIIIIZZ(C2226908hE c2226908hE, int i, final boolean z, final long j) {
        SmartImageView smartImageView = this.h;
        if (smartImageView != null) {
            LightenImageRequestBuilder lightenImageRequestBuilderLoad = Lighten.load(c2226908hE);
            lightenImageRequestBuilderLoad.LIZLLL(new int[]{i, i});
            lightenImageRequestBuilderLoad.callerId("MusicDetailFragment");
            lightenImageRequestBuilderLoad.into(smartImageView);
            lightenImageRequestBuilderLoad.display(new ImageDisplayListener() { // from class: X.0knb
                @Override // com.bytedance.lighten.core.listener.ImageDisplayListener
                public final void onIntermediateImageFailed(Uri uri, Throwable th) {
                }

                @Override // com.bytedance.lighten.core.listener.ImageDisplayListener
                public final void onIntermediateImageSet(Uri uri, ImageInfo imageInfo) {
                }

                @Override // com.bytedance.lighten.core.listener.ImageDisplayListener
                public final void onRelease(Uri uri) {
                }

                @Override // com.bytedance.lighten.core.listener.ImageDisplayListener
                public final void onStart(Uri uri, View view) {
                }

                @Override // com.bytedance.lighten.core.listener.ImageDisplayListener
                public final void onFailed(Uri uri, View view, Throwable th) {
                    long jCurrentTimeMillis = System.currentTimeMillis() - j;
                    if (z) {
                        C1337530knk.LIZLLL(Long.valueOf(jCurrentTimeMillis), false, false);
                    }
                }

                @Override // com.bytedance.lighten.core.listener.ImageDisplayListener
                public final void onComplete(Uri uri, View view, ImageInfo imageInfo, Animatable animatable) {
                    if (z) {
                        C1337530knk.LIZLLL(Long.valueOf(System.currentTimeMillis() - j), true, false);
                    }
                }
            });
        }
    }
}
