package com.ss.android.ugc.aweme.editSticker.text;

import X.C0S1H;
import X.C0SZZ;
import X.C715310Ruw;
import X.InterfaceC1921570zzk;
import X.InterfaceC727550SZa;
import X.InterfaceC739630St4;
import Y.AConsumerS104S0100000_17;
import android.content.Context;
import android.graphics.Bitmap;
import android.view.View;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.tools.sticker.text.TextStickerModel;
import io.reactivex.Observable;
import io.reactivex.ObservableEmitter;
import io.reactivex.ObservableOnSubscribe;
import io.reactivex.schedulers.Schedulers;
import kotlin.Pair;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.ALambdaS21S0100001_17;
import kotlin.jvm.internal.ALambdaS490S0200000_17;
import kotlin.jvm.internal.ALambdaS8S0100002_17;
import kotlin.jvm.internal.ALambdaS901S0100000_17;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes10.dex */
public final class VETextStickerPerformer implements InterfaceC1921570zzk {
    public final TextStickerModel LIZ;
    public final Context LIZIZ;
    public volatile boolean LIZJ;
    public String LIZLLL;
    public String LJ;
    public float LJFF;
    public float LJI;
    public C0SZZ LJII;
    public final boolean LJIIIIZZ;
    public InterfaceC739630St4 LJIIIZ;
    public float LJIIJ;
    public float LJIIJJI;

    @Override // X.InterfaceC1921570zzk
    public final void LIZIZ() {
        LJFF();
    }

    public final void LJFF() {
        InterfaceC727550SZa interfaceC727550SZaLIZ;
        InterfaceC739630St4 interfaceC739630St4 = this.LJIIIZ;
        if (interfaceC739630St4 != null && (interfaceC727550SZaLIZ = interfaceC739630St4.LIZ()) != null && !this.LIZJ) {
            this.LIZJ = true;
            final String str = (String) CollectionsKt___CollectionsKt.getOrNull(this.LIZ.getTextList(), 0);
            if (str != null) {
                final float alpha = this.LIZ.getAlpha();
                final Context context = this.LIZIZ;
                String strLIZ = interfaceC727550SZaLIZ.LIZ();
                StringBuilder sb = StringBuilderCache.get();
                sb.append(strLIZ);
                sb.append(System.currentTimeMillis());
                sb.append(".png");
                final String strRelease = StringBuilderCache.release(sb);
                Observable observableCreate = Observable.create(new ObservableOnSubscribe() { // from class: X.0SZg
                    public final /* synthetic */ float LIZJ = 13.0f;
                    public final /* synthetic */ int LJ = -1;

                    @Override // io.reactivex.ObservableOnSubscribe
                    public final void subscribe(ObservableEmitter<C0SZZ> it) {
                        Intrinsics.checkNotNullParameter(it, "it");
                        TextView textView = new TextView(context);
                        textView.setText(str);
                        textView.setTextSize(1, this.LIZJ);
                        textView.setAlpha(alpha);
                        textView.setTextColor(this.LJ);
                        textView.setDrawingCacheEnabled(true);
                        textView.measure(View.MeasureSpec.makeMeasureSpec(0, 0), View.MeasureSpec.makeMeasureSpec(0, 0));
                        textView.layout(0, 0, textView.getMeasuredWidth(), textView.getMeasuredHeight());
                        Bitmap drawingCache = textView.getDrawingCache();
                        C0SZZ c0szz = new C0SZZ(strRelease);
                        if (drawingCache != null) {
                            Bitmap bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap(drawingCache);
                            Intrinsics.checkNotNullExpressionValue(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap, "createBitmap(...)");
                            c0szz.LIZIZ = bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap.getWidth();
                            c0szz.LIZJ = bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap.getHeight();
                            textView.destroyDrawingCache();
                            if (C527200KfD.LIZIZ(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap, strRelease)) {
                                it.onNext(c0szz);
                                it.onComplete();
                                return;
                            }
                        }
                        it.onError(new Exception("save failed"));
                    }
                });
                Intrinsics.checkNotNullExpressionValue(observableCreate, "create(...)");
                observableCreate.subscribeOn(Schedulers.io()).subscribe(new AConsumerS104S0100000_17(new ALambdaS490S0200000_17(this, interfaceC727550SZaLIZ, 45), 1));
            }
        }
    }

    public final void LJI() {
        InterfaceC739630St4 interfaceC739630St4;
        InterfaceC727550SZa interfaceC727550SZaLIZ;
        TextStickerModel textStickerModel = this.LIZ;
        String str = this.LIZLLL;
        String str2 = "";
        if (str == null) {
            str = "";
        }
        textStickerModel.setNleAudioTrackUuid(str);
        this.LIZ.setCenterX(this.LJIIJ);
        this.LIZ.setCenterY(this.LJIIJJI);
        this.LIZ.setScale(this.LJI);
        TextStickerModel textStickerModel2 = this.LIZ;
        String str3 = this.LIZLLL;
        if (str3 != null) {
            str2 = str3;
        }
        textStickerModel2.setNleAudioTrackUuid(str2);
        if (this.LJII != null && (interfaceC739630St4 = this.LJIIIZ) != null && (interfaceC727550SZaLIZ = interfaceC739630St4.LIZ()) != null) {
            this.LIZ.setNormalizedWidth(r4.LIZIZ / interfaceC727550SZaLIZ.LIZIZ().getFirst().floatValue());
            this.LIZ.setNormalizedHeight(r4.LIZJ / interfaceC727550SZaLIZ.LIZIZ().getSecond().floatValue());
        }
    }

    @Override // X.InterfaceC1921570zzk
    public final void LIZJ(InterfaceC739630St4 group) {
        Intrinsics.checkNotNullParameter(group, "group");
        this.LJIIIZ = group;
    }

    @Override // X.InterfaceC1921570zzk
    public final void LIZLLL(float f) {
        InterfaceC727550SZa interfaceC727550SZaLIZ;
        C0S1H editor;
        InterfaceC739630St4 interfaceC739630St4;
        InterfaceC727550SZa interfaceC727550SZaLIZ2;
        C0S1H editor2;
        if (this.LJFF < 0.0f) {
            this.LJFF = f;
        }
        this.LJI *= f / this.LJFF;
        this.LJFF = f;
        if (this.LJIIIIZZ && (interfaceC739630St4 = this.LJIIIZ) != null && (interfaceC727550SZaLIZ2 = interfaceC739630St4.LIZ()) != null && (editor2 = interfaceC727550SZaLIZ2.getEditor()) != null) {
            C715310Ruw.LIZLLL("VETextStickerPerformer#log", editor2, new ALambdaS21S0100001_17(this, f, 1));
        }
        InterfaceC739630St4 interfaceC739630St42 = this.LJIIIZ;
        if (interfaceC739630St42 != null && (interfaceC727550SZaLIZ = interfaceC739630St42.LIZ()) != null && (editor = interfaceC727550SZaLIZ.getEditor()) != null) {
            C715310Ruw.LIZLLL("VETextStickerPerformer#onDirectorScale", editor, new ALambdaS901S0100000_17(this, 61));
        }
        if (this.LJIIJ != -1.0f) {
            LJI();
        }
    }

    @Override // X.InterfaceC1921570zzk
    public final void LIZ(Pair<Pair<Float, Float>, Pair<Float, Float>> x) {
        InterfaceC739630St4 interfaceC739630St4;
        InterfaceC727550SZa interfaceC727550SZaLIZ;
        Intrinsics.checkNotNullParameter(x, "x");
        if (this.LJII != null && (interfaceC739630St4 = this.LJIIIZ) != null && (interfaceC727550SZaLIZ = interfaceC739630St4.LIZ()) != null) {
            Pair<Float, Float> pairLIZIZ = interfaceC727550SZaLIZ.LIZIZ();
            float fFloatValue = x.getFirst().getFirst().floatValue();
            x.getSecond().getFirst().floatValue();
            float fFloatValue2 = x.getSecond().getSecond().floatValue();
            float f = fFloatValue + ((r6.LIZIZ * this.LJI) / 2);
            float fDip2Px = UIUtils.dip2Px(this.LIZIZ, 2.0f);
            float fFloatValue3 = f / pairLIZIZ.getFirst().floatValue();
            float fFloatValue4 = ((fDip2Px + fFloatValue2) + (r6.LIZJ / 2)) / pairLIZIZ.getSecond().floatValue();
            C715310Ruw.LIZLLL("VETextStickerPerformer#onDirectorRectBoundUpdate", interfaceC727550SZaLIZ.getEditor(), new ALambdaS8S0100002_17(this, fFloatValue3, fFloatValue4, 0));
            this.LJIIJ = fFloatValue3;
            this.LJIIJJI = fFloatValue4;
            LJI();
        }
    }

    public VETextStickerPerformer(Context context, TextStickerModel model) {
        Intrinsics.checkNotNullParameter(model, "model");
        Intrinsics.checkNotNullParameter(context, "context");
        this.LIZ = model;
        this.LIZIZ = context;
        this.LIZLLL = "";
        this.LJFF = -1.0f;
        this.LJI = 1.0f;
        this.LJIIIIZZ = true;
        this.LJIIJ = -1.0f;
        this.LJIIJJI = -1.0f;
    }

    @Override // X.InterfaceC1921570zzk
    public final void LJ(float f, float f2) {
        InterfaceC727550SZa interfaceC727550SZaLIZ;
        InterfaceC739630St4 interfaceC739630St4 = this.LJIIIZ;
        if (interfaceC739630St4 != null && (interfaceC727550SZaLIZ = interfaceC739630St4.LIZ()) != null) {
            Pair<Float, Float> pairLIZIZ = interfaceC727550SZaLIZ.LIZIZ();
            this.LJIIJ += f / pairLIZIZ.getFirst().floatValue();
            this.LJIIJJI += f2 / pairLIZIZ.getSecond().floatValue();
            C715310Ruw.LIZLLL("VETextStickerPerformer#onDirectorMove", interfaceC727550SZaLIZ.getEditor(), new ALambdaS901S0100000_17(this, 60));
            LJI();
        }
    }
}
