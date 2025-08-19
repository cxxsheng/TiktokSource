package com.ss.android.ugc.gamora.recorder.text;

import X.AbstractC2274651Dts;
import X.C0GRP;
import X.C0T61;
import X.C1EHJ;
import X.C2268221DjV;
import X.C2274291DtI;
import X.C680150QfK;
import X.C680160QfL;
import X.C680170QfM;
import X.C692300Qyv;
import X.C701330RWe;
import X.C706770RhA;
import X.C738390Sr4;
import X.C738400Sr5;
import X.C740080Stn;
import X.InterfaceC1395400mJ5;
import X.InterfaceC685800QoR;
import X.InterfaceC686120Qox;
import X.InterfaceC740100Stp;
import Y.AConsumerS104S0100000_17;
import Y.AOSubscribeS763S0100000_12;
import android.content.res.Configuration;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import com.GlobalProxyLancet;
import com.bytedance.als.ui.state.UIEvent;
import com.bytedance.android.live.core.utils.rxutils.RxUtilKt;
import com.bytedance.objectcontainer.ObjectContainer;
import com.ss.android.ugc.aweme.adaptation.AVScreenAdaptPresenter;
import com.ss.android.ugc.aweme.editsticker.delegate.RecordEditDataDelegate;
import com.ss.android.ugc.aweme.editsticker.delegate.RecordPageEventDelegate;
import com.ss.android.ugc.aweme.model.TextExtraStruct;
import com.ss.android.ugc.aweme.nativetext.BaseNativeTextInputScene;
import com.ss.android.ugc.aweme.nativetext.BaseNativeTextInputUIComponent;
import com.ss.android.ugc.aweme.nativetext.NativeTextContentData;
import com.ss.android.ugc.aweme.property.ToolAddScTextRootScene;
import com.ss.android.ugc.aweme.services.composer.common.Creation;
import com.ss.android.ugc.aweme.services.composer.track.TrackingContext;
import com.ss.android.ugc.aweme.shortvideo.ShortVideoContext;
import com.ss.android.ugc.aweme.shortvideo.editmodel.EditReportModel;
import com.ss.android.ugc.aweme.singlecreation.SCreationPageTag;
import com.ss.android.ugc.aweme.sticker.template.GenericTemplate;
import com.ss.android.ugc.aweme.text.NativeTextMobHelper;
import com.ss.android.ugc.aweme.text.NativeTextTemplateModel;
import com.ss.ugc.aweme.creation.DataConfig;
import com.ss.ugc.aweme.creation.TextConfig;
import io.reactivex.Observable;
import io.reactivex.ObservableEmitter;
import io.reactivex.ObservableOnSubscribe;
import io.reactivex.Scheduler;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.schedulers.Schedulers;
import java.io.IOException;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS241S0300000_18;
import kotlin.jvm.internal.ALambdaS27S0010000_17;
import kotlin.jvm.internal.ALambdaS32S0001000_17;
import kotlin.jvm.internal.ALambdaS491S0200000_18;
import kotlin.jvm.internal.ALambdaS847S0100000_16;
import kotlin.jvm.internal.ALambdaS848S0100000_17;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes10.dex */
public final class RecordTextInputUIComponent extends BaseNativeTextInputUIComponent<InterfaceC686120Qox, C1EHJ> implements InterfaceC686120Qox {
    public static final /* synthetic */ KProperty<Object>[] w;
    public AbstractC2274651Dts k;
    public final Lazy l;

    /* renamed from: m, reason: collision with root package name */
    public int f14035m;
    public final CompositeDisposable n;
    public final C680150QfK o;
    public final C680150QfK p;
    public final C680160QfL q;
    public String r;
    public final C692300Qyv<Boolean> s;

    /* renamed from: t, reason: collision with root package name */
    public final Function0<C1EHJ> f14036t;
    public String u;
    public List<GenericTemplate> v;

    @Override // com.ss.android.ugc.aweme.nativetext.BaseNativeTextInputUIComponent
    public final int E0() {
        return 0;
    }

    @Override // com.ss.android.ugc.aweme.nativetext.BaseNativeTextInputUIComponent
    public final int F0() {
        return 0;
    }

    @Override // com.ss.android.ugc.aweme.nativetext.BaseNativeTextInputUIComponent
    public final void Q0() {
    }

    @Override // com.ss.android.ugc.aweme.nativetext.BaseNativeTextInputUIComponent
    public final void d1() {
    }

    @Override // com.ss.android.ugc.aweme.nativetext.BaseNativeTextInputUIComponent
    public final void g1() {
    }

    @Override // com.ss.android.ugc.aweme.nativetext.BaseNativeTextInputUIComponent
    public final String getContentType() {
        return "native_text";
    }

    @Override // com.ss.android.ugc.aweme.nativetext.BaseNativeTextInputUIComponent
    public final String getEnterFrom() {
        return "simplified_text_editor_page";
    }

    @Override // com.ss.android.ugc.aweme.nativetext.BaseNativeTextInputUIComponent
    public final String n1() {
        return "NativeTextMode";
    }

    @Override // com.ss.android.ugc.aweme.nativetext.BaseNativeTextInputUIComponent
    public final int D0() {
        return this.f14035m;
    }

    @Override // com.bytedance.als.ui.UIStateComponent
    public final Function0<C1EHJ> getSceneActions() {
        return this.f14036t;
    }

    @Override // com.ss.android.ugc.aweme.nativetext.BaseNativeTextInputUIComponent
    public final TrackingContext B0() {
        return C0T61.LIZIZ(getShortVideoContext());
    }

    public final ShortVideoContext getShortVideoContext() {
        return (ShortVideoContext) this.o.getValue(this, w[0]);
    }

    @Override // com.ss.android.ugc.aweme.nativetext.BaseNativeTextInputUIComponent
    public final int k1() {
        return C706770RhA.LJIILIIL(C2274291DtI.LJ(this));
    }

    @Override // com.bytedance.als.LogicComponent
    public final void onDestroy() {
        super.onDestroy();
        this.n.dispose();
    }

    @Override // com.ss.android.ugc.aweme.nativetext.BaseNativeTextInputUIComponent
    public final String t0() {
        String str = getShortVideoContext().F;
        Intrinsics.checkNotNullExpressionValue(str, "getCreationId(...)");
        return str;
    }

    @Override // com.ss.android.ugc.aweme.nativetext.BaseNativeTextInputUIComponent
    public final AbstractC2274651Dts x0() {
        AbstractC2274651Dts abstractC2274651Dts = this.k;
        if (abstractC2274651Dts != null) {
            return abstractC2274651Dts;
        }
        Intrinsics.throwUninitializedPropertyAccessException("parentScene");
        return null;
    }

    @Override // com.ss.android.ugc.aweme.nativetext.BaseNativeTextInputUIComponent
    public final BaseNativeTextInputScene z0() {
        return (BaseNativeTextInputScene) this.l.getValue();
    }

    @Override // com.ss.android.ugc.aweme.nativetext.BaseNativeTextInputUIComponent
    public final String A0() {
        String shootWay;
        EditReportModel editReportModel = getShortVideoContext().getEditReportModel();
        if (editReportModel == null || (shootWay = editReportModel.getShootWay()) == null) {
            return "";
        }
        return shootWay;
    }

    @Override // com.ss.android.ugc.aweme.nativetext.BaseNativeTextInputUIComponent
    public final int c1() {
        return Math.max(AVScreenAdaptPresenter.LIZ.LJIIJJI(576, 1024, C706770RhA.LIZIZ(C2274291DtI.LJFF(this)), null, true).leftMargin, 0);
    }

    @Override // com.ss.android.ugc.aweme.nativetext.BaseNativeTextInputUIComponent
    public final String getContentSource() {
        String contentSource;
        EditReportModel editReportModel = getShortVideoContext().getEditReportModel();
        if (editReportModel == null || (contentSource = editReportModel.getContentSource()) == null) {
            return "";
        }
        return contentSource;
    }

    @Override // com.ss.android.ugc.aweme.nativetext.BaseNativeTextInputUIComponent, com.bytedance.als.LogicComponent
    public final void onCreate() {
        String templateId;
        DataConfig dataConfig;
        TextConfig textConfig;
        super.onCreate();
        Creation creation = getShortVideoContext().U6;
        if (creation != null && (dataConfig = creation.getDataConfig()) != null && (textConfig = dataConfig.getTextConfig()) != null) {
            templateId = textConfig.getTemplateId();
        } else {
            templateId = null;
        }
        this.r = templateId;
    }

    @Override // com.ss.android.ugc.aweme.nativetext.BaseNativeTextInputUIComponent
    public final C738400Sr5 u0() {
        return C738390Sr4.LIZJ((RecordEditDataDelegate) new RecordPageEventDelegate(this.a).b.getValue());
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(RecordTextInputUIComponent.class, "shortVideoContext", "getShortVideoContext()Lcom/ss/android/ugc/aweme/shortvideo/ShortVideoContext;", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(RecordTextInputUIComponent.class, "textApi", "getTextApi()Lcom/ss/android/ugc/aweme/text/TextInputLogicApi;", 0);
        Reflection.property1(propertyReference1Impl2);
        PropertyReference1Impl propertyReference1Impl3 = new PropertyReference1Impl(RecordTextInputUIComponent.class, "bottomApi", "getBottomApi()Lcom/ss/android/ugc/aweme/shortvideo/shootmode/NewBottomTabRootApi;", 0);
        Reflection.property1(propertyReference1Impl3);
        w = new KProperty[]{propertyReference1Impl, propertyReference1Impl2, propertyReference1Impl3};
    }

    @Override // com.ss.android.ugc.aweme.nativetext.BaseNativeTextInputUIComponent
    public final void I0() {
        super.I0();
        this.s.LJFF(Boolean.FALSE);
        o1(false);
        InterfaceC685800QoR interfaceC685800QoR = (InterfaceC685800QoR) this.q.getValue(this, w[2]);
        if (interfaceC685800QoR != null) {
            interfaceC685800QoR.LJJJLIIL(true);
        }
    }

    @Override // com.ss.android.ugc.aweme.nativetext.BaseNativeTextInputUIComponent
    public final void O0() {
        super.O0();
        this.s.LJFF(Boolean.TRUE);
        o1(true);
        C680160QfL c680160QfL = this.q;
        KProperty<?>[] kPropertyArr = w;
        InterfaceC685800QoR interfaceC685800QoR = (InterfaceC685800QoR) c680160QfL.getValue(this, kPropertyArr[2]);
        if (interfaceC685800QoR != null) {
            interfaceC685800QoR.LJJJLIIL(false);
        }
        ((InterfaceC740100Stp) this.p.getValue(this, kPropertyArr[1])).Sb0(false, new InterfaceC1395400mJ5() { // from class: X.0Stl
            @Override // X.InterfaceC1395400mJ5
            public final void onError(String error) {
                Intrinsics.checkNotNullParameter(error, "error");
            }

            @Override // X.InterfaceC1395400mJ5
            public final void onSuccess(List<GenericTemplate> panels) {
                Intrinsics.checkNotNullParameter(panels, "panels");
                this.LIZ.v = panels;
            }
        });
    }

    @Override // com.ss.android.ugc.aweme.nativetext.BaseNativeTextInputUIComponent
    public final String a1() {
        Creation creation;
        DataConfig dataConfig;
        TextConfig textConfig;
        String text;
        if (!ToolAddScTextRootScene.LIZ() || (creation = getShortVideoContext().U6) == null || (dataConfig = creation.getDataConfig()) == null || (textConfig = dataConfig.getTextConfig()) == null || (text = textConfig.getText()) == null) {
            return "";
        }
        return text;
    }

    @Override // com.ss.android.ugc.aweme.nativetext.BaseNativeTextInputUIComponent
    public final UIEvent<Pair<String, List<TextExtraStruct>>> m1() {
        DataConfig dataConfig;
        TextConfig textConfig;
        String text;
        Creation creation = getShortVideoContext().U6;
        if (creation == null || (dataConfig = creation.getDataConfig()) == null || (textConfig = dataConfig.getTextConfig()) == null || (text = textConfig.getText()) == null) {
            return null;
        }
        return new UIEvent<>(TuplesKt.to(text, null));
    }

    @Override // com.ss.android.ugc.aweme.nativetext.BaseNativeTextInputUIComponent, X.InterfaceC740690Sum
    public final void LJIIJJI(int i) {
        super.LJIIJJI(i);
    }

    @Override // com.ss.android.ugc.aweme.nativetext.BaseNativeTextInputUIComponent, X.InterfaceC429690GmK
    public final void onConfigurationChanged(Configuration newConfig) {
        Intrinsics.checkNotNullParameter(newConfig, "newConfig");
        super.onConfigurationChanged(newConfig);
        setState(new ALambdaS32S0001000_17(c1(), 18));
    }

    public final void p1(boolean z) {
        if (C701330RWe.LJIL(getShortVideoContext())) {
            C2268221DjV.LIZ().LJJLJLI().LJII(C2274291DtI.LJ(this), SCreationPageTag.TEXT);
            return;
        }
        C0GRP c0grp = (C0GRP) this.a.LJIILIIL(null, C0GRP.class);
        if (c0grp == null) {
            return;
        }
        c0grp.fr();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RecordTextInputUIComponent(ObjectContainer diContainer) {
        super(diContainer);
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        this.l = LazyKt__LazyJVMKt.lazy(new ALambdaS847S0100000_16(diContainer, 1284));
        this.n = new CompositeDisposable();
        this.o = C680170QfM.LIZ(this.a, ShortVideoContext.class);
        this.p = C680170QfM.LIZ(this.a, InterfaceC740100Stp.class);
        this.q = C680170QfM.LIZIZ(this.a, InterfaceC685800QoR.class);
        this.s = new C692300Qyv<>(Boolean.FALSE);
        this.f14036t = new ALambdaS848S0100000_17(this, 1319);
    }

    @Override // X.InterfaceC686120Qox
    public final void Jn0(AbstractC2274651Dts parentScene, int i) {
        Intrinsics.checkNotNullParameter(parentScene, "parentScene");
        this.k = parentScene;
        this.f14035m = i;
    }

    public final void q1(NativeTextContentData contentData, NativeTextTemplateModel nativeTextTemplateModel) {
        Intrinsics.checkNotNullParameter(contentData, "contentData");
        if (nativeTextTemplateModel == null) {
            C740080Stn c740080Stn = NativeTextMobHelper.LIZIZ;
            c740080Stn.LIZLLL = 1;
            c740080Stn.LIZIZ = 1;
            c740080Stn.LIZJ = null;
            Observable observableCreate = Observable.create(new ObservableOnSubscribe() { // from class: X.0Ss3
                @Override // io.reactivex.ObservableOnSubscribe
                public final void subscribe(ObservableEmitter<Pair<String, Bitmap>> emitter) throws Throwable {
                    Intrinsics.checkNotNullParameter(emitter, "emitter");
                    String strLIZ = C429940Gmj.LIZ(C2274291DtI.LJFF(this.LIZ), this.LIZ.t0());
                    int i = new C738060SqX().LIZ.getInt("native_text_edit_bg_color", -15395563);
                    Bitmap bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap(324, 900, Bitmap.Config.ARGB_8888);
                    Canvas canvas = new Canvas(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap);
                    Paint paint = new Paint();
                    paint.setColor(i);
                    paint.setStyle(Paint.Style.FILL);
                    paint.setAntiAlias(true);
                    canvas.drawRect(0.0f, 0.0f, 324, 900, paint);
                    Intrinsics.checkNotNullExpressionValue(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap, "apply(...)");
                    if (strLIZ.length() > 0) {
                        emitter.onNext(new Pair<>(strLIZ, bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap));
                    } else {
                        emitter.onError(new IOException("Failed to copy empty image asset to cache"));
                    }
                }
            });
            Scheduler schedulerIo = Schedulers.io();
            Intrinsics.checkNotNullExpressionValue(schedulerIo, "io()");
            Observable observableSubscribeOn = observableCreate.subscribeOn(schedulerIo);
            Intrinsics.checkNotNullExpressionValue(observableSubscribeOn, "subscribeOn(...)");
            this.n.add(RxUtilKt.LJ(observableSubscribeOn).subscribe(new AConsumerS104S0100000_17(new ALambdaS491S0200000_18(this, contentData, 284), 46)));
            return;
        }
        C740080Stn c740080Stn2 = NativeTextMobHelper.LIZIZ;
        c740080Stn2.LIZLLL = 0;
        c740080Stn2.LIZIZ = 0;
        c740080Stn2.LIZJ = String.valueOf(nativeTextTemplateModel.getTemplateId());
        Observable observableCreate2 = Observable.create(new AOSubscribeS763S0100000_12(nativeTextTemplateModel, 20));
        Scheduler schedulerIo2 = Schedulers.io();
        Intrinsics.checkNotNullExpressionValue(schedulerIo2, "io()");
        Observable observableSubscribeOn2 = observableCreate2.subscribeOn(schedulerIo2);
        Intrinsics.checkNotNullExpressionValue(observableSubscribeOn2, "subscribeOn(...)");
        this.n.add(RxUtilKt.LJ(observableSubscribeOn2).subscribe(new AConsumerS104S0100000_17(new ALambdaS241S0300000_18(this, nativeTextTemplateModel, contentData, 138), 46)));
    }

    @Override // com.ss.android.ugc.aweme.nativetext.BaseNativeTextInputUIComponent
    public final void P0(int i, int i2, int i3, CharSequence charSequence) {
        boolean z;
        super.P0(i, i2, i3, charSequence);
        if (charSequence != null && !StringsKt__StringsKt.isBlank(charSequence)) {
            z = false;
        } else {
            z = true;
        }
        setState(new ALambdaS27S0010000_17(true ^ z, 32));
    }
}
