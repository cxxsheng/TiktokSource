package com.ss.android.ugc.aweme.shortvideo.edit.newcover.preview;

import X.AbstractC765770Tu8;
import X.AbstractC769490U0i;
import X.C0U0S;
import X.C0U0T;
import X.C0U10;
import X.C0U11;
import X.C0U14;
import X.C0U16;
import X.C0U1U;
import X.C1373670lk2;
import X.C1883160yzn;
import X.C1H2L;
import X.C2268221DjV;
import X.C2289908rO;
import X.C587902Aw;
import X.C758310Ti6;
import X.C759160TjT;
import X.C765610Tts;
import X.C765760Tu7;
import X.C765780Tu9;
import X.C765800TuB;
import X.C765820TuD;
import X.C769420U0b;
import X.C769580U0r;
import X.C769600U0t;
import X.InterfaceC428000Gjb;
import X.InterfaceC679930Qey;
import X.InterfaceC769410U0a;
import X.InterfaceC769530U0m;
import X.InterfaceC769630U0w;
import X.InterfaceC769660U0z;
import Y.ACListenerS18S0200000_4;
import Y.ACallableS113S0200000_18;
import Y.AConsumerS105S0100000_18;
import android.app.Activity;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Matrix;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.Animatable;
import android.net.Uri;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LifecycleOwnerKt;
import androidx.lifecycle.MutableLiveData;
import bolts.Task;
import com.GlobalProxyLancet;
import com.bytedance.dux.tools.ViewExtensionsKt;
import com.bytedance.ies.cutsame.util.Size;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.objectcontainer.ObjectContainer;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.scene.ktx.SceneExtensionsKt;
import com.facebook.drawee.backends.pipeline.Fresco;
import com.facebook.drawee.backends.pipeline.PipelineDraweeControllerBuilder;
import com.facebook.drawee.controller.AbstractDraweeController;
import com.facebook.drawee.view.SimpleDraweeView;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.publish.settingsmanager.bean.RequestToken;
import com.ss.android.ugc.aweme.setting.CoverToolsExperienceOpt;
import com.ss.android.ugc.aweme.shortvideo.edit.newcover.nle.PreviewNleResourceManager;
import com.ss.android.ugc.aweme.shortvideo.edit.newcover.pick.manager.AutoCutManager;
import com.ss.android.ugc.aweme.shortvideo.edit.newcover.preview.ClipEditPreviewScene;
import com.ss.android.ugc.aweme.shortvideo.edit.newcover.preview.PreviewApiComponent;
import com.ss.android.ugc.aweme.shortvideo.edit.newcover.preview.ratio.AspectRatio;
import com.ss.android.ugc.aweme.shortvideo.edit.newcover.preview.ratio.PreviewRatioConfig;
import com.ss.android.ugc.aweme.shortvideo.edit.newcover.preview.view.NleImagePreview;
import com.ss.android.ugc.aweme.shortvideo.edit.newcover.preview.view.PreviewAutoCutView;
import com.ss.android.ugc.aweme.shortvideo.edit.newcover.preview.view.PreviewBorderView;
import com.ss.android.ugc.aweme.shortvideo.edit.newcover.preview.view.PreviewPinchView;
import com.ss.android.ugc.aweme.shortvideo.edit.newcover.preview.view.PreviewRatioView;
import com.ss.android.ugc.aweme.shortvideo.edit.newcover.preview.view.PreviewViewLayout;
import com.ss.android.ugc.aweme.shortvideo.editmodel.EditReportModel;
import com.ss.android.ugc.aweme.shortvideo.newcover.ICoverEditData;
import com.ss.android.ugc.aweme.shortvideo.newcover.InfiniCoverEditData;
import com.ss.android.ugc.aweme.shortvideo.uikit.CreativeStyleProgressBuilder;
import com.ss.android.ugc.aweme.shortvideo.uikit.factory.CreativeStyleProgressFactory;
import com.ss.android.ugc.aweme.thread.ThreadPoolHelper;
import com.ss.android.ugc.aweme.tools.imagetemplate.api.TemplatePanelApi;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.ugc.android.davinciresource.jni.DAVResource;
import com.ss.ugc.android.davinciresource.jni.DAVResourceFetchCallback;
import com.ss.ugc.aweme.creative.CoverClipParams;
import com.ss.ugc.aweme.creative.NleCoverEditDraftModel;
import io.reactivex.Observable;
import io.reactivex.ObservableEmitter;
import io.reactivex.ObservableOnSubscribe;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import io.reactivex.schedulers.Schedulers;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS316S0000000_18;
import kotlin.jvm.internal.ALambdaS241S0300000_18;
import kotlin.jvm.internal.ALambdaS491S0200000_18;
import kotlin.jvm.internal.ALambdaS849S0100000_18;
import kotlin.jvm.internal.ALambdaS902S0100000_18;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.ranges.RangesKt___RangesKt;
import org.greenrobot.eventbus.Subscribe;
import t.TimonTransmit;

/* loaded from: classes11.dex */
public final class ClipEditPreviewScene extends AbstractC769490U0i {
    public InterfaceC679930Qey l;

    /* renamed from: m, reason: collision with root package name */
    public PreviewViewLayout f12462m;
    public Disposable n;
    public Disposable o;
    public PreviewRatioView p;
    public PreviewAutoCutView q;
    public PreviewBorderView r;
    public final Lazy s;

    /* renamed from: t, reason: collision with root package name */
    public final MutableLiveData<Integer> f12463t;
    public final MutableLiveData<C0U0S> u;
    public InterfaceC428000Gjb v;
    public final C0U0T w;
    public boolean x;

    @Override // com.ss.android.ugc.aweme.shortvideo.edit.newcover.preview.PreviewApiComponent
    public final MutableLiveData Bv0() {
        return this.u;
    }

    @Override // com.ss.android.ugc.aweme.shortvideo.edit.newcover.preview.PreviewApiComponent
    public final MutableLiveData lN0() {
        return this.f12463t;
    }

    @Override // com.ss.android.ugc.aweme.shortvideo.edit.newcover.preview.PreviewApiComponent
    public final void i00() {
        LLJLIL().LJIJJ();
    }

    @Override // com.ss.android.ugc.aweme.shortvideo.edit.newcover.preview.PreviewApiComponent
    public final InterfaceC769530U0m lx() {
        return LLJLIL();
    }

    @Override // com.ss.android.ugc.aweme.shortvideo.edit.newcover.preview.PreviewApiComponent
    public final void cc0() {
        C769600U0t c769600U0t;
        PreviewPinchView previewPinchView;
        PreviewViewLayout previewViewLayout = this.f12462m;
        if (previewViewLayout != null && (c769600U0t = previewViewLayout.f) != null && (previewPinchView = c769600U0t.a) != null) {
            previewPinchView.LJIILIIL();
        }
    }

    @Override // com.bytedance.scene.Scene
    public final void onDestroy() {
        super.onDestroy();
        Disposable disposable = this.o;
        if (disposable != null) {
            disposable.dispose();
        }
    }

    @Override // com.ss.android.ugc.aweme.shortvideo.edit.newcover.preview.PreviewApiComponent
    public final C0U1U pc1() {
        return LLJLIL().LJIJI();
    }

    public final void LLLIIIIL() {
        PreviewAutoCutView previewAutoCutView = this.q;
        if (previewAutoCutView != null) {
            previewAutoCutView.setImageResource(R.drawable.__res_0x7f0829a2);
        }
        PreviewAutoCutView previewAutoCutView2 = this.q;
        if (previewAutoCutView2 != null) {
            previewAutoCutView2.setSelected(true);
        }
        PreviewBorderView previewBorderView = this.r;
        if (previewBorderView != null) {
            previewBorderView.setColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#FACE15"));
        }
    }

    @Override // com.ss.android.ugc.aweme.shortvideo.edit.newcover.preview.PreviewApiComponent
    public final int Ym0() {
        PreviewViewLayout previewViewLayout = this.f12462m;
        if (previewViewLayout != null) {
            C769600U0t c769600U0t = previewViewLayout.f;
            if (c769600U0t != null) {
                return c769600U0t.a.getLayoutParams().width;
            }
            return 0;
        }
        return 1000;
    }

    public final boolean LLLFF() {
        InfiniCoverEditData infiniCoverEditData;
        EditReportModel editReportModel;
        ICoverEditData iCoverEditDataLLJJIJIL = LLJJIJIL();
        if (iCoverEditDataLLJJIJIL instanceof InfiniCoverEditData) {
            infiniCoverEditData = (InfiniCoverEditData) iCoverEditDataLLJJIJIL;
        } else {
            infiniCoverEditData = null;
        }
        if (infiniCoverEditData == null || (editReportModel = infiniCoverEditData.getEditReportModel()) == null) {
            return false;
        }
        Integer requestCode = editReportModel.getRequestCode();
        int uniqueCode = RequestToken.MIDDLE_VIDEO_CHOOSE_COVER_NEW.getUniqueCode();
        if (requestCode == null || requestCode.intValue() != uniqueCode) {
            return false;
        }
        return true;
    }

    @Override // com.ss.android.ugc.aweme.shortvideo.edit.newcover.preview.PreviewApiComponent
    public final float[] xC() {
        PreviewViewLayout previewViewLayout = this.f12462m;
        if (previewViewLayout != null) {
            C769600U0t c769600U0t = previewViewLayout.f;
            if (c769600U0t != null) {
                PreviewPinchView previewPinchView = c769600U0t.a;
                previewPinchView.getClass();
                Matrix matrix = new Matrix(previewPinchView.f12466m);
                float[] fArr = new float[9];
                matrix.getValues(fArr);
                return fArr;
            }
            return new float[0];
        }
        return new float[0];
    }

    @Override // com.ss.android.ugc.aweme.shortvideo.edit.newcover.preview.PreviewApiComponent
    public final void xG() {
        PreviewViewLayout previewViewLayout = this.f12462m;
        if (previewViewLayout != null && !C0U14.LIZ(previewViewLayout.getVideoResSize())) {
            PreviewRatioView previewRatioView = this.p;
            if (previewRatioView != null && ViewExtensionsKt.isVisibile(previewRatioView)) {
                PreviewRatioView previewRatioView2 = this.p;
                if (previewRatioView2 != null) {
                    C1373670lk2.LIZJ(previewRatioView2);
                    return;
                }
                return;
            }
            PreviewRatioView previewRatioView3 = this.p;
            if (previewRatioView3 == null) {
                return;
            }
            C759160TjT.LJ(previewRatioView3);
        }
    }

    @Override // com.ss.android.ugc.aweme.shortvideo.edit.newcover.preview.PreviewApiComponent
    public final RectF PS() {
        C769600U0t c769600U0t;
        int i;
        int i2;
        int i3;
        PreviewViewLayout previewViewLayout = this.f12462m;
        if (previewViewLayout == null || (c769600U0t = previewViewLayout.f) == null) {
            return null;
        }
        RectF rectFLJIIIIZZ = c769600U0t.a.LJIIIIZZ(null);
        float fWidth = rectFLJIIIIZZ.width();
        float fHeight = rectFLJIIIIZZ.height();
        if (fWidth <= 0.0f || fHeight <= 0.0f) {
            return null;
        }
        Rect borderBound = c769600U0t.c.getBorderBound();
        int i4 = 0;
        if (borderBound != null) {
            i = borderBound.left;
            i2 = borderBound.top;
            i3 = borderBound.right;
            i4 = borderBound.bottom;
        } else {
            i = 0;
            i2 = 0;
            i3 = 0;
        }
        float f = i;
        float f2 = rectFLJIIIIZZ.left;
        float f3 = (f - f2) / fWidth;
        float f4 = (i3 - f2) / fWidth;
        float f5 = rectFLJIIIIZZ.top;
        return new RectF(f3, (i2 - f5) / fHeight, f4, (i4 - f5) / fHeight);
    }

    @Override // X.AbstractC769490U0i, com.bytedance.scene.Scene
    public final void onDestroyView() {
        PreviewViewLayout previewViewLayout;
        NleImagePreview nleImagePreview;
        C769600U0t imageViewPreview;
        PreviewPinchView previewPinchView;
        super.onDestroyView();
        PreviewViewLayout previewViewLayout2 = this.f12462m;
        if (previewViewLayout2 != null && (imageViewPreview = previewViewLayout2.getImageViewPreview()) != null && (previewPinchView = imageViewPreview.a) != null) {
            previewPinchView.q.remove(this.w);
        }
        if (CoverToolsExperienceOpt.INSTANCE.enable() && (previewViewLayout = this.f12462m) != null && (nleImagePreview = previewViewLayout.g) != null) {
            Animatable animatable = nleImagePreview.o;
            if (animatable != null) {
                animatable.stop();
            }
            QmiHandler.removeCallbacksAndMessages2(nleImagePreview.q, null);
            LinearLayout linearLayout = nleImagePreview.f12464m;
            if (linearLayout != null) {
                linearLayout.setVisibility(8);
            }
            nleImagePreview.p = false;
        }
        EventBusWrapper.unregister(this);
    }

    @Override // com.ss.android.ugc.aweme.shortvideo.edit.newcover.preview.PreviewApiComponent
    public final List<Float> Zr() {
        NleImagePreview nleImagePreview;
        String strLJIIL;
        Boolean boolValueOf;
        PreviewViewLayout previewViewLayout = this.f12462m;
        if (previewViewLayout == null || (nleImagePreview = previewViewLayout.g) == null || !nleImagePreview.r) {
            return null;
        }
        C0U1U c0u1u = nleImagePreview.j;
        if (c0u1u == null || (strLJIIL = c0u1u.LJIIL()) == null) {
            strLJIIL = "";
        }
        C0U1U c0u1u2 = nleImagePreview.j;
        if (c0u1u2 != null) {
            boolValueOf = Boolean.valueOf(c0u1u2.LIZJ(strLJIIL, nleImagePreview.e.getElementBounds()));
        } else {
            boolValueOf = null;
        }
        if (!Intrinsics.areEqual(boolValueOf, Boolean.TRUE)) {
            return null;
        }
        float[] elementBounds = nleImagePreview.e.getElementBounds();
        float rectWidth = nleImagePreview.e.getRectWidth();
        float rectHeight = nleImagePreview.e.getRectHeight();
        float f = elementBounds[0];
        float f2 = elementBounds[1];
        int height = nleImagePreview.e.getHeight();
        int width = nleImagePreview.e.getWidth();
        float f3 = 0;
        float f4 = 1;
        return CollectionsKt__CollectionsKt.mutableListOf(Float.valueOf(RangesKt___RangesKt.coerceIn(Math.abs(C587902Aw.LIZ((f3 - f) / rectWidth, 4)), 0.0f, 1.0f)), Float.valueOf(RangesKt___RangesKt.coerceIn(Math.abs(C587902Aw.LIZ(((f3 - f2) / rectHeight) + f4, 4)), 0.0f, 1.0f)), Float.valueOf(RangesKt___RangesKt.coerceIn(Math.abs(C587902Aw.LIZ((width - f) / rectWidth, 4)), 0.0f, 1.0f)), Float.valueOf(Math.abs(RangesKt___RangesKt.coerceIn(C587902Aw.LIZ(f4 + ((height - f2) / rectHeight), 4), 0.0f, 1.0f))));
    }

    @Override // com.ss.android.ugc.aweme.shortvideo.edit.newcover.preview.PreviewApiComponent
    public final void gN(boolean z) {
        PreviewViewLayout previewViewLayout = this.f12462m;
        if (previewViewLayout != null) {
            previewViewLayout.setRecommendCoverIsShow(z);
        }
    }

    @Override // com.ss.android.ugc.aweme.shortvideo.edit.newcover.preview.PreviewApiComponent
    public final void Fv0(Function1<? super Bitmap, Unit> callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        PreviewViewLayout previewViewLayout = this.f12462m;
        if (previewViewLayout != null) {
            previewViewLayout.LIZ(callback);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r0v8, types: [X.0U0T] */
    public ClipEditPreviewScene(ObjectContainer diContainer) {
        super(diContainer);
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        this.s = LazyKt__LazyJVMKt.lazy(AFLambdaS316S0000000_18.get$arr$(408));
        this.f12463t = new MutableLiveData<>(0);
        this.u = new MutableLiveData<>();
        this.w = new InterfaceC769410U0a() { // from class: X.0U0T
            @Override // X.InterfaceC769410U0a
            public final void LIZ(String event, boolean z) {
                Intrinsics.checkNotNullParameter(event, "event");
                this.LIZ.LLJJJIL().LJIILJJIL(this.LIZ.LLJJJ().LJFF, event, z);
                AutoCutManager.LIZLLL = false;
                EventBusWrapper.post(new C769420U0b(false));
            }
        };
    }

    @Subscribe
    public final void updateAutoCutState(C769420U0b event) {
        Intrinsics.checkNotNullParameter(event, "event");
        if (event.LIZ) {
            LLLIIIIL();
            return;
        }
        PreviewAutoCutView previewAutoCutView = this.q;
        if (previewAutoCutView != null) {
            previewAutoCutView.setImageResource(R.drawable.__res_0x7f0829a3);
        }
        PreviewAutoCutView previewAutoCutView2 = this.q;
        if (previewAutoCutView2 != null) {
            previewAutoCutView2.setSelected(false);
        }
        PreviewBorderView previewBorderView = this.r;
        if (previewBorderView == null) {
            return;
        }
        previewBorderView.setColor(-1);
    }

    @Override // com.ss.android.ugc.aweme.shortvideo.edit.newcover.preview.PreviewApiComponent
    public final void MX(Bitmap bitmap) {
        PreviewViewLayout previewViewLayout;
        Intrinsics.checkNotNullParameter(bitmap, "bitmap");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("preview bitmap isRecoveringDraft=");
        sb.append(this.x);
        C765610Tts.LIZ("PreviewScene", StringBuilderCache.release(sb));
        if (!this.x && !Intrinsics.areEqual(LLJJIJIIJIL(), C765760Tu7.LIZ) && (previewViewLayout = this.f12462m) != null) {
            C769600U0t c769600U0t = previewViewLayout.f;
            if (c769600U0t != null) {
                c769600U0t.a.setImageBitmap(bitmap);
                c769600U0t.LIZ(1, false);
            }
            previewViewLayout.LJ(3);
        }
    }

    @Override // com.ss.android.ugc.aweme.shortvideo.edit.newcover.preview.PreviewApiComponent
    public final void Tq(Bitmap bitmap) {
        PreviewViewLayout previewViewLayout;
        Intrinsics.checkNotNullParameter(bitmap, "bitmap");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("endPreview bitmap isRecoveringDraft=");
        sb.append(this.x);
        C765610Tts.LIZ("PreviewScene", StringBuilderCache.release(sb));
        if (!this.x && !Intrinsics.areEqual(LLJJIJIIJIL(), C765760Tu7.LIZ) && (previewViewLayout = this.f12462m) != null) {
            C769600U0t c769600U0t = previewViewLayout.f;
            if (c769600U0t != null) {
                c769600U0t.a.setImageBitmap(bitmap);
                c769600U0t.LIZ(1, false);
            }
            previewViewLayout.LJ(3);
        }
    }

    public final void LLL(boolean z) {
        boolean z2;
        AspectRatio aspectRatio;
        AspectRatio aspectRatio2;
        CoverClipParams coverClipParams;
        NleCoverEditDraftModel nleCoverEditDraftModel = LLJJIJIL().getNleCoverEditDraftModel();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("initData hasDraft ");
        if (nleCoverEditDraftModel != null) {
            z2 = true;
        } else {
            z2 = false;
        }
        sb.append(z2);
        sb.append("，nleCoverTemplateDraftModel=");
        sb.append(nleCoverEditDraftModel);
        C765610Tts.LIZ("PreviewScene", StringBuilderCache.release(sb));
        Size size = new Size(LLJJIJIL().videoWidth(LLJJL().getPackIndex()), LLJJIJIL().videoHeight(LLJJL().getPackIndex()));
        String str = "";
        if (nleCoverEditDraftModel != null && C758310Ti6.LIZ(nleCoverEditDraftModel) && !z) {
            AbstractC765770Tu8 abstractC765770Tu8LLJJIJIIJIL = LLJJIJIIJIL();
            C765760Tu7 c765760Tu7 = C765760Tu7.LIZ;
            if (Intrinsics.areEqual(abstractC765770Tu8LLJJIJIIJIL, c765760Tu7)) {
                coverClipParams = LLJJL().getCoverClipParams();
            } else {
                coverClipParams = nleCoverEditDraftModel.getCoverClipParams();
            }
            if (coverClipParams == null) {
                return;
            }
            AspectRatio aspectRatio3 = C765820TuD.LIZ(coverClipParams);
            PreviewViewLayout previewViewLayout = this.f12462m;
            if (previewViewLayout != null) {
                Size size2 = new Size(coverClipParams.getPreviewCoverOriginWidth(), coverClipParams.getPreviewCoverOriginHeight());
                Intrinsics.checkNotNullParameter(aspectRatio3, "aspectRatio");
                previewViewLayout.a = size;
                previewViewLayout.b = aspectRatio3;
                previewViewLayout.LJFF(size2);
            }
            if (Intrinsics.areEqual(LLJJIJIIJIL(), c765760Tu7)) {
                String draftCoverTemplateId = nleCoverEditDraftModel.getDraftCoverTemplateId();
                if (draftCoverTemplateId != null) {
                    str = draftCoverTemplateId;
                }
                if (str.length() == 0) {
                    LLJZIJLIL(coverClipParams, nleCoverEditDraftModel);
                } else {
                    Lazy lazy = TemplatePanelApi.LIZ;
                    this.o = TemplatePanelApi.LIZJ(str).subscribeOn(Schedulers.from(ThreadPoolHelper.getBackgroundExecutor())).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS105S0100000_18((Function1) new ALambdaS241S0300000_18(this, coverClipParams, nleCoverEditDraftModel, 33), 18), new AConsumerS105S0100000_18((Function1) new ALambdaS241S0300000_18(this, coverClipParams, nleCoverEditDraftModel, 34), 18));
                }
            } else {
                this.u.postValue(new C0U0S(true, true, nleCoverEditDraftModel));
                this.x = false;
            }
            AbstractC765770Tu8 abstractC765770Tu8LLJJIJIIJIL2 = LLJJIJIIJIL();
            abstractC765770Tu8LLJJIJIIJIL2.getClass();
            if (!Intrinsics.areEqual(abstractC765770Tu8LLJJIJIIJIL2, c765760Tu7)) {
                LifecycleOwnerKt.getLifecycleScope(this).launchWhenResumed(new ClipEditPreviewScene$initPreviewData$1(this, coverClipParams, null));
            }
        } else {
            if (Intrinsics.areEqual(LLJJIJIIJIL(), C765760Tu7.LIZ)) {
                CoverClipParams coverClipParams2 = LLJJL().getCoverClipParams();
                if (coverClipParams2 == null) {
                    return;
                }
                if (CoverToolsExperienceOpt.INSTANCE.enable()) {
                    LLJLIL().LJIILJJIL(coverClipParams2, z, z);
                } else {
                    InterfaceC769530U0m interfaceC769530U0mLLJLIL = LLJLIL();
                    String draftClipImageFilePath = coverClipParams2.getDraftClipImageFilePath();
                    if (draftClipImageFilePath != null) {
                        str = draftClipImageFilePath;
                    }
                    interfaceC769530U0mLLJLIL.LJ(coverClipParams2.getDraftCoverWidth(), coverClipParams2.getDraftCoverHeight(), str, z, z);
                }
                AspectRatio aspectRatio4 = C765820TuD.LIZ(coverClipParams2);
                PreviewViewLayout previewViewLayout2 = this.f12462m;
                if (previewViewLayout2 != null) {
                    Size size3 = new Size(coverClipParams2.getPreviewCoverOriginWidth(), coverClipParams2.getPreviewCoverOriginHeight());
                    Intrinsics.checkNotNullParameter(aspectRatio4, "aspectRatio");
                    previewViewLayout2.a = size;
                    previewViewLayout2.b = aspectRatio4;
                    previewViewLayout2.LJFF(size3);
                }
                PreviewViewLayout previewViewLayout3 = this.f12462m;
                if (previewViewLayout3 != null) {
                    previewViewLayout3.LJ(2);
                }
            } else {
                PreviewViewLayout previewViewLayout4 = this.f12462m;
                if (previewViewLayout4 != null) {
                    if (C0U14.LIZ(size)) {
                        aspectRatio = AspectRatio.Ratio3_4.INSTANCE;
                    } else {
                        aspectRatio = AspectRatio.Ratio16_10.INSTANCE;
                    }
                    Intrinsics.checkNotNullParameter(aspectRatio, "aspectRatio");
                    previewViewLayout4.a = size;
                    previewViewLayout4.b = aspectRatio;
                    previewViewLayout4.LJFF(size);
                }
            }
            this.u.postValue(new C0U0S(false, false, null));
        }
        MutableLiveData<PreviewRatioConfig> mutableLiveData = this.c;
        PreviewViewLayout previewViewLayout5 = this.f12462m;
        if (previewViewLayout5 == null || (aspectRatio2 = previewViewLayout5.getAspectRatio()) == null) {
            aspectRatio2 = AspectRatio.Ratio16_10.INSTANCE;
        }
        mutableLiveData.setValue(new PreviewRatioConfig(aspectRatio2));
    }

    @Override // com.ss.android.ugc.aweme.shortvideo.edit.newcover.preview.PreviewApiComponent
    public final void O30(RectF rectF, boolean z) {
        C769600U0t c769600U0t;
        Intrinsics.checkNotNullParameter(rectF, "rectF");
        PreviewViewLayout previewViewLayout = this.f12462m;
        if (previewViewLayout != null && (c769600U0t = previewViewLayout.f) != null) {
            PreviewPinchView previewPinchView = c769600U0t.a;
            previewPinchView.j = rectF;
            if (z) {
                previewPinchView.invalidate();
            }
        }
    }

    public final void LLJZIJLIL(CoverClipParams coverClipParams, NleCoverEditDraftModel nleCoverEditDraftModel) {
        this.x = true;
        if (CoverToolsExperienceOpt.INSTANCE.enable()) {
            LLJLIL().LIZJ(coverClipParams, nleCoverEditDraftModel);
        } else {
            InterfaceC769530U0m interfaceC769530U0mLLJLIL = LLJLIL();
            String draftClipImageFilePath = coverClipParams.getDraftClipImageFilePath();
            if (draftClipImageFilePath == null) {
                draftClipImageFilePath = "";
            }
            interfaceC769530U0mLLJLIL.LJIIIIZZ(nleCoverEditDraftModel, draftClipImageFilePath, coverClipParams.getDraftCoverWidth(), coverClipParams.getDraftCoverHeight());
        }
        PreviewViewLayout previewViewLayout = this.f12462m;
        if (previewViewLayout != null) {
            previewViewLayout.LJ(2);
        }
    }

    public final Disposable LLLII(final String str, InterfaceC769630U0w interfaceC769630U0w) {
        Disposable disposableSubscribe = Observable.create(new ObservableOnSubscribe() { // from class: com.ss.android.ugc.aweme.shortvideo.edit.newcover.preview.ClipEditPreviewScene$loadTemplateResource$disposable$1
            /* JADX WARN: Multi-variable type inference failed */
            /* JADX WARN: Type inference failed for: r0v5, types: [X.0U4n] */
            @Override // io.reactivex.ObservableOnSubscribe
            public final void subscribe(ObservableEmitter<C0U11> emitter) {
                Intrinsics.checkNotNullParameter(emitter, "emitter");
                PreviewNleResourceManager previewNleResourceManagerLLJLLIL = this.LIZ.LLJLLIL();
                String mediaId = str;
                final ALambdaS491S0200000_18 aLambdaS491S0200000_18 = new ALambdaS491S0200000_18((ObservableEmitter) emitter, (ObservableEmitter<C0U11>) this.LIZ, (ClipEditPreviewScene) 41);
                previewNleResourceManagerLLJLLIL.getClass();
                Intrinsics.checkNotNullParameter(mediaId, "mediaId");
                C2268221DjV.LIZ().LJLJJL().LJFF(mediaId, new DAVResourceFetchCallback() { // from class: X.0U4n
                    @Override // com.ss.ugc.android.davinciresource.jni.DAVResourceFetchCallback
                    public final void onProgress(int i) {
                    }

                    @Override // com.ss.ugc.android.davinciresource.jni.DAVResourceFetchCallback
                    public final void onError(int i) {
                        aLambdaS491S0200000_18.invoke(null);
                    }

                    @Override // com.ss.ugc.android.davinciresource.jni.DAVResourceFetchCallback
                    public final void onSuccess(DAVResource dAVResource) {
                        aLambdaS491S0200000_18.invoke(dAVResource);
                    }
                });
            }
        }).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS105S0100000_18((Function1) new ALambdaS902S0100000_18(interfaceC769630U0w, (InterfaceC769630U0w<C0U10>) 128), 18), new AConsumerS105S0100000_18((Function1) new ALambdaS902S0100000_18(interfaceC769630U0w, (InterfaceC769630U0w<C0U10>) 129), 18));
        Intrinsics.checkNotNull(disposableSubscribe);
        return disposableSubscribe;
    }

    @Override // com.ss.android.ugc.aweme.shortvideo.edit.newcover.preview.PreviewApiComponent
    public final void rA(int i, int i2) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("updateCoverSize width=");
        sb.append(i);
        sb.append(",height=");
        sb.append(i2);
        C765610Tts.LIZ("PreviewScene", StringBuilderCache.release(sb));
        PreviewViewLayout previewViewLayout = this.f12462m;
        if (previewViewLayout != null) {
            previewViewLayout.LJFF(new Size(i, i2));
        }
    }

    @Override // com.bytedance.scene.Scene
    public final void onViewCreated(View view, Bundle bundle) {
        Size videoResSize;
        C769600U0t imageViewPreview;
        PreviewPinchView previewPinchView;
        PreviewBorderView previewBorderView;
        List<InterfaceC769660U0z> onPreviewLayoutCompleteListeners;
        List<InterfaceC769660U0z> onPreviewLayoutCompleteListeners2;
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        Activity activity = getActivity();
        Intrinsics.checkNotNull(activity, "null cannot be cast to non-null type androidx.appcompat.app.AppCompatActivity");
        C769580U0r.LIZ((FragmentActivity) activity, this);
        this.f12462m = (PreviewViewLayout) findViewById(R.id.ugn);
        PreviewRatioView previewRatioView = (PreviewRatioView) findViewById(R.id.ugj);
        this.p = previewRatioView;
        if (previewRatioView != null) {
            C1373670lk2.LIZLLL(previewRatioView, new ALambdaS849S0100000_18(this, 70));
        }
        final PreviewViewLayout previewViewLayout = this.f12462m;
        if (previewViewLayout != null) {
            AbstractC765770Tu8 config = LLJJIJIIJIL();
            C765800TuB newCoverEditContext = LLJJJ();
            final MutableLiveData<Integer> previewState = this.f12463t;
            Intrinsics.checkNotNullParameter(config, "config");
            Intrinsics.checkNotNullParameter(newCoverEditContext, "newCoverEditContext");
            Intrinsics.checkNotNullParameter(previewState, "previewState");
            if (Intrinsics.areEqual(config, C765780Tu9.LIZ)) {
                Context context = previewViewLayout.getContext();
                Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                previewViewLayout.f = new C769600U0t(context, previewViewLayout);
            } else if (Intrinsics.areEqual(config, C765760Tu7.LIZ)) {
                Context context2 = previewViewLayout.getContext();
                Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
                previewViewLayout.g = new NleImagePreview(context2, previewViewLayout);
            } else {
                Context context3 = previewViewLayout.getContext();
                Intrinsics.checkNotNullExpressionValue(context3, "getContext(...)");
                previewViewLayout.g = new NleImagePreview(context3, previewViewLayout);
                Context context4 = previewViewLayout.getContext();
                Intrinsics.checkNotNullExpressionValue(context4, "getContext(...)");
                C769600U0t c769600U0t = new C769600U0t(context4, previewViewLayout);
                previewViewLayout.f = c769600U0t;
                c769600U0t.d = new C0U16() { // from class: X.0U0p
                    @Override // X.C0U16
                    public final void LIZ() {
                        C769600U0t imageViewPreview2 = previewViewLayout.getImageViewPreview();
                        if (imageViewPreview2 == null) {
                            return;
                        }
                        previewViewLayout.LJ(2);
                        Task.callInBackground(new ACallableS113S0200000_18(new ALambdaS491S0200000_18((MutableLiveData) previewState, (MutableLiveData<Integer>) previewViewLayout, (PreviewViewLayout) 42), imageViewPreview2, 1));
                    }
                };
            }
            previewViewLayout.i = config;
            previewViewLayout.j = previewState;
        }
        PreviewViewLayout previewViewLayout2 = this.f12462m;
        if (previewViewLayout2 != null) {
            InterfaceC769530U0m previewRender = ((PreviewApiComponent) this.b.getValue(this, AbstractC769490U0i.k[0])).lx();
            Intrinsics.checkNotNullParameter(previewRender, "previewRender");
            previewViewLayout2.e = previewRender;
            NleImagePreview nleImagePreview = previewViewLayout2.g;
            if (nleImagePreview != null) {
                nleImagePreview.k = previewRender;
                C0U1U c0u1uLJIJI = previewRender.LJIJI();
                nleImagePreview.j = c0u1uLJIJI;
                if (c0u1uLJIJI != null) {
                    c0u1uLJIJI.LJIIIZ(nleImagePreview);
                }
            }
        }
        PreviewViewLayout previewViewLayout3 = this.f12462m;
        if (previewViewLayout3 != null && (onPreviewLayoutCompleteListeners2 = previewViewLayout3.getOnPreviewLayoutCompleteListeners()) != null) {
            onPreviewLayoutCompleteListeners2.add(this.p);
        }
        if (((Boolean) this.s.getValue()).booleanValue() && LLJJIJIIJIL().LIZ()) {
            PreviewViewLayout previewViewLayout4 = this.f12462m;
            if (previewViewLayout4 != null) {
                previewBorderView = (PreviewBorderView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(previewViewLayout4, R.id.ugd);
            } else {
                previewBorderView = null;
            }
            this.r = previewBorderView;
            PreviewAutoCutView previewAutoCutView = (PreviewAutoCutView) findViewById(R.id.ugc);
            this.q = previewAutoCutView;
            if (previewAutoCutView != null) {
                C1373670lk2.LIZLLL(previewAutoCutView, new ALambdaS849S0100000_18(this, 71));
            }
            ICoverEditData iCoverEditDataLLJJIJIL = LLJJIJIL();
            if ((iCoverEditDataLLJJIJIL instanceof InfiniCoverEditData) && ((InfiniCoverEditData) iCoverEditDataLLJJIJIL).getCreationData().getEditorData().isCoverUsedAutoCut()) {
                AutoCutManager.LIZLLL = true;
                LLLIIIIL();
            }
            PreviewViewLayout previewViewLayout5 = this.f12462m;
            if (previewViewLayout5 != null && (onPreviewLayoutCompleteListeners = previewViewLayout5.getOnPreviewLayoutCompleteListeners()) != null) {
                onPreviewLayoutCompleteListeners.add(this.q);
            }
        }
        PreviewViewLayout previewViewLayout6 = this.f12462m;
        if (previewViewLayout6 != null && (imageViewPreview = previewViewLayout6.getImageViewPreview()) != null && (previewPinchView = imageViewPreview.a) != null) {
            previewPinchView.q.add(this.w);
        }
        LLJLIL().LJFF(new C1H2L() { // from class: X.0U0o
            @Override // X.C1H2L
            public final void LIZIZ() {
                final ClipEditPreviewScene clipEditPreviewScene = this.LIZ;
                C530420KkP.LIZIZ(new Runnable() { // from class: X.0U0s
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        InterfaceC679930Qey interfaceC679930Qey;
                        PreviewViewLayout previewViewLayout7 = clipEditPreviewScene.f12462m;
                        if (previewViewLayout7 != null && (interfaceC679930Qey = previewViewLayout7.o) != null) {
                            interfaceC679930Qey.dismiss();
                            previewViewLayout7.o = null;
                        }
                    }
                });
            }

            @Override // X.C1H2L
            public final void LJ() {
                final ClipEditPreviewScene clipEditPreviewScene = this.LIZ;
                C530420KkP.LIZIZ(new Runnable() { // from class: X.0U0x
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        PreviewViewLayout previewViewLayout7 = clipEditPreviewScene.f12462m;
                        if (previewViewLayout7 != null) {
                            previewViewLayout7.LJI();
                        }
                    }
                });
            }

            @Override // X.C1H2L
            public final void LJFF() {
                C765610Tts.LIZ("PreviewScene", "onDraftRecycleStart");
                this.LIZ.x = true;
            }

            @Override // X.C1H2L
            public final void onRenderComplete() {
                final ClipEditPreviewScene clipEditPreviewScene = this.LIZ;
                C530420KkP.LIZIZ(new Runnable() { // from class: X.0U47
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        PreviewViewLayout previewViewLayout7;
                        NleImagePreview nleImagePreview2;
                        PreviewViewLayout previewViewLayout8 = clipEditPreviewScene.f12462m;
                        if (previewViewLayout8 != null) {
                            previewViewLayout8.LJ(1);
                        }
                        if (CoverToolsExperienceOpt.INSTANCE.enable() && (previewViewLayout7 = clipEditPreviewScene.f12462m) != null && (nleImagePreview2 = previewViewLayout7.g) != null) {
                            if (nleImagePreview2.f12465t) {
                                LinearLayout linearLayout = nleImagePreview2.f12464m;
                                if (linearLayout != null) {
                                    linearLayout.setVisibility(8);
                                    return;
                                }
                                return;
                            }
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append("res:///");
                            sb.append(R.drawable.__res_0x7f080349);
                            Uri uri = Uri.parse(StringBuilderCache.release(sb));
                            C0U4A c0u4a = new C0U4A(nleImagePreview2, new Ref.IntRef());
                            PipelineDraweeControllerBuilder pipelineDraweeControllerBuilderNewDraweeControllerBuilder = Fresco.newDraweeControllerBuilder();
                            pipelineDraweeControllerBuilderNewDraweeControllerBuilder.setUri(uri);
                            pipelineDraweeControllerBuilderNewDraweeControllerBuilder.setAutoPlayAnimations(false);
                            pipelineDraweeControllerBuilderNewDraweeControllerBuilder.setControllerListener(c0u4a);
                            AbstractDraweeController abstractDraweeControllerBuild = pipelineDraweeControllerBuilderNewDraweeControllerBuilder.build();
                            SimpleDraweeView simpleDraweeView = nleImagePreview2.n;
                            if (simpleDraweeView == null) {
                                return;
                            }
                            simpleDraweeView.setController(abstractDraweeControllerBuild);
                        }
                    }
                });
            }

            @Override // X.C1H2L
            public final boolean LIZJ(String layerId) {
                Intrinsics.checkNotNullParameter(layerId, "layerId");
                return false;
            }

            @Override // X.C1H2L
            public final void LIZLLL(boolean z, NleCoverEditDraftModel nleCoverTemplateDraftModel) {
                Intrinsics.checkNotNullParameter(nleCoverTemplateDraftModel, "nleCoverTemplateDraftModel");
                StringBuilder sb = StringBuilderCache.get();
                sb.append("onDraftRecycleComplete ");
                sb.append(z);
                C765610Tts.LIZ("PreviewScene", StringBuilderCache.release(sb));
                ClipEditPreviewScene clipEditPreviewScene = this.LIZ;
                clipEditPreviewScene.x = false;
                clipEditPreviewScene.u.postValue(new C0U0S(true, z, nleCoverTemplateDraftModel));
            }

            @Override // X.C1H2L
            public final void LIZ(int i, Object obj, String str) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("PreviewRenderCallback onError(");
                sb.append(i);
                sb.append(',');
                sb.append(obj);
                sb.append(',');
                sb.append(str);
                sb.append(')');
                C765610Tts.LIZ("PreviewScene", StringBuilderCache.release(sb));
            }
        });
        this.c.observe(this, new C2289908rO(new ALambdaS902S0100000_18(this, 130)));
        LLL(false);
        PreviewViewLayout previewViewLayout7 = this.f12462m;
        if (previewViewLayout7 != null && (videoResSize = previewViewLayout7.getVideoResSize()) != null && C0U14.LIZ(videoResSize)) {
            AutoCutManager.LIZ.LJFF(AspectRatio.Ratio3_4.INSTANCE.getValue());
        } else {
            AutoCutManager.LIZ.LJFF(AspectRatio.Ratio16_10.INSTANCE.getValue());
        }
        PreviewViewLayout previewViewLayout8 = this.f12462m;
        if (previewViewLayout8 != null) {
            TimonTransmit.android_view_View_post(previewViewLayout8, new Runnable() { // from class: X.0TuG
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    ViewGroup.LayoutParams layoutParams;
                    if (this.a.LLJJIJIIJIL().LIZ()) {
                        PreviewViewLayout previewViewLayout9 = this.a.f12462m;
                        if (previewViewLayout9 != null) {
                            int height = previewViewLayout9.getHeight();
                            ClipEditPreviewScene clipEditPreviewScene = this.a;
                            PreviewViewLayout previewViewLayout10 = clipEditPreviewScene.f12462m;
                            if (previewViewLayout10 != null) {
                                previewViewLayout10.setPreviewHeight(height);
                            }
                            PreviewViewLayout previewViewLayout11 = clipEditPreviewScene.f12462m;
                            if (previewViewLayout11 != null && (layoutParams = previewViewLayout11.getLayoutParams()) != null) {
                                layoutParams.height = height;
                                return;
                            }
                            return;
                        }
                        return;
                    }
                    PreviewViewLayout previewViewLayout12 = this.a.f12462m;
                    if (previewViewLayout12 == null) {
                        return;
                    }
                    int height2 = previewViewLayout12.getHeight();
                    PreviewViewLayout previewViewLayout13 = this.a.f12462m;
                    if (previewViewLayout13 == null) {
                        return;
                    }
                    previewViewLayout13.setPreviewHeight(height2);
                }
            });
        }
        EventBusWrapper.register(this);
    }

    @Override // com.bytedance.scene.Scene
    public final View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle bundle) throws Throwable {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        Intrinsics.checkNotNullParameter(container, "container");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d012a, container, false);
        Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "null cannot be cast to non-null type android.view.ViewGroup");
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
    }

    public static final void LLJLLL(ClipEditPreviewScene clipEditPreviewScene, AspectRatio aspectRatio, boolean z) {
        if (clipEditPreviewScene.LLJJIJIIJIL().LIZ()) {
            clipEditPreviewScene.LLJJIJIL().clearNleCoverDraftModel();
        }
        clipEditPreviewScene.c.setValue(new PreviewRatioConfig(aspectRatio));
        AutoCutManager.LIZ.LJFF(aspectRatio.getValue());
        if (clipEditPreviewScene.LLLFF() && z && !clipEditPreviewScene.LLJJJ().LJIIJJI) {
            clipEditPreviewScene.LLJJJ().LJIIJJI = true;
        }
    }

    @Override // com.ss.android.ugc.aweme.shortvideo.edit.newcover.preview.PreviewApiComponent
    public final void Uh0(String mediaId, final String templateId, final List layerInfo, final Function1 function1, final boolean z) {
        InterfaceC679930Qey interfaceC679930QeyLIZ;
        InterfaceC679930Qey interfaceC679930Qey;
        Intrinsics.checkNotNullParameter(mediaId, "mediaId");
        Intrinsics.checkNotNullParameter(templateId, "templateId");
        Intrinsics.checkNotNullParameter(layerInfo, "layerInfo");
        Activity activity = getActivity();
        if (activity != null) {
            CreativeStyleProgressBuilder creativeStyleProgressBuilder = new CreativeStyleProgressBuilder();
            creativeStyleProgressBuilder.LIZ.LIZIZ = true;
            String string = activity.getString(R.string.__res_0x7f11717e);
            C1883160yzn c1883160yzn = creativeStyleProgressBuilder.LIZ;
            c1883160yzn.LIZJ = string;
            c1883160yzn.LIZLLL = false;
            creativeStyleProgressBuilder.LIZ(CreativeStyleProgressBuilder.CancelType.VISIBLE);
            creativeStyleProgressBuilder.LIZ.LJII = new ACListenerS18S0200000_4(this, function1, 324);
            interfaceC679930QeyLIZ = CreativeStyleProgressFactory.LIZ(activity, 1532, creativeStyleProgressBuilder);
        } else {
            interfaceC679930QeyLIZ = null;
        }
        this.l = interfaceC679930QeyLIZ;
        LLJLLIL().getClass();
        if (!C2268221DjV.LIZ().LJLJJL().LJ(mediaId) && (interfaceC679930Qey = this.l) != null) {
            interfaceC679930Qey.show();
        }
        this.n = LLLII(mediaId, new InterfaceC769630U0w<C0U10>() { // from class: X.0U0n
            @Override // X.InterfaceC769630U0w
            public final void onProgress(float f) {
                InterfaceC679930Qey interfaceC679930Qey2 = this.LIZ.l;
                if (interfaceC679930Qey2 != null) {
                    interfaceC679930Qey2.T1((int) (f * 100));
                }
            }

            @Override // X.InterfaceC769630U0w
            public final void onComplete(C0U10 c0u10) {
                PreviewApiComponent.ExecuteTemplateResult executeTemplateResult;
                C0U10 c0u102 = c0u10;
                final ClipEditPreviewScene clipEditPreviewScene = this.LIZ;
                SceneExtensionsKt.LIZLLL(clipEditPreviewScene, new Runnable() { // from class: X.0U0y
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        InterfaceC679930Qey interfaceC679930Qey2 = clipEditPreviewScene.l;
                        if (interfaceC679930Qey2 != null) {
                            interfaceC679930Qey2.dismiss();
                        }
                    }
                }, 300L);
                if (c0u102 == null) {
                    Function1<PreviewApiComponent.ExecuteTemplateResult, Unit> function12 = function1;
                    if (function12 != null) {
                        function12.invoke(PreviewApiComponent.ExecuteTemplateResult.FAILED);
                        return;
                    }
                    return;
                }
                this.LIZ.LLJLLIL().LIZJ = c0u102.LIZIZ;
                this.LIZ.LLJLIL().LIZIZ(c0u102.LIZ, templateId, c0u102.LIZIZ, z, layerInfo);
                Function1<PreviewApiComponent.ExecuteTemplateResult, Unit> function13 = function1;
                if (function13 == null) {
                    return;
                }
                if (c0u102.LIZJ) {
                    executeTemplateResult = PreviewApiComponent.ExecuteTemplateResult.SUCCESS_CACHE;
                } else {
                    executeTemplateResult = PreviewApiComponent.ExecuteTemplateResult.SUCCESS;
                }
                function13.invoke(executeTemplateResult);
            }
        });
    }
}
