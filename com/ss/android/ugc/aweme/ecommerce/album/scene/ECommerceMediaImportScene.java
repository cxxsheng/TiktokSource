package com.ss.android.ugc.aweme.ecommerce.album.scene;

import X.AbstractC2274651Dts;
import X.C0LRM;
import X.C0M9D;
import X.C0MAG;
import X.C0MB1;
import X.C0MB3;
import X.C2134908Hw;
import X.C546910LQg;
import X.C547070LQw;
import X.C567970M9g;
import X.C568050M9o;
import X.C568460MBd;
import X.C706770RhA;
import X.InterfaceC546900LQf;
import X.InterfaceC568000M9j;
import X.InterfaceC568410MAy;
import X.InterfaceC568420MAz;
import Y.AConsumerS100S0100000_13;
import android.app.Activity;
import android.content.Context;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.lifecycle.MutableLiveData;
import com.GlobalProxyLancet;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.creativex.mediaimport.preview.internal.main.MaterialAndPreviewCombiner;
import com.bytedance.creativex.mediaimport.repository.api.MediaType;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.ecommerce.album.validator.CheckVideoLegalPreValidator;
import com.ss.android.ugc.aweme.ecommerce.util.ECommerceMobHelper;
import com.ss.android.ugc.aweme.ecommerce.util.ECommerceTrackData;
import com.ss.android.ugc.aweme.setting.AlbumImageRatio;
import com.ss.android.ugc.tools.utils.FileAdapterUtils;
import com.ss.android.vesdk.VEConstant$CODEC_ID;
import com.ss.android.vesdk.VEUtils;
import com.vivo.push.BuildConfig;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import io.reactivex.functions.Consumer;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS367S0000000_13;
import kotlin.jvm.internal.ALambdaS538S0200000_13;
import kotlin.jvm.internal.ALambdaS833S0100000_2;
import kotlin.jvm.internal.ALambdaS844S0100000_13;
import kotlin.jvm.internal.ALambdaS886S0100000_2;
import kotlin.jvm.internal.ALambdaS897S0100000_13;
import kotlin.jvm.internal.ALambdaS934S0100000_50;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;

/* loaded from: classes6.dex */
public final class ECommerceMediaImportScene extends AbstractC2274651Dts {
    public static final /* synthetic */ int g = 0;
    public final Function1<List<? extends InterfaceC568000M9j>, Unit> a;
    public final Function0<Unit> b;
    public final C0MB3 c;
    public final CompositeDisposable d;
    public C568050M9o e;
    public final C2134908Hw f;

    @Override // com.bytedance.scene.Scene
    public final void onDestroyView() {
        super.onDestroyView();
        this.d.clear();
    }

    @Override // com.bytedance.scene.Scene
    public final void onActivityCreated(Bundle bundle) {
        super.onActivityCreated(bundle);
        requireViewById(R.id.v31).setMinimumHeight(C706770RhA.LJIILIIL(requireSceneContext()));
        final C568050M9o c568050M9o = new C568050M9o(this, (C0M9D) LazyKt__LazyJVMKt.lazy(new ALambdaS844S0100000_13(this, 236)).getValue(), AFLambdaS367S0000000_13.get$arr$(59), null, null, BuildConfig.VERSION_CODE);
        this.e = c568050M9o;
        InterfaceC568420MAz<InterfaceC568000M9j> interfaceC568420MAz = c568050M9o.LJI;
        if (interfaceC568420MAz != null) {
            Disposable disposableSubscribe = interfaceC568420MAz.Y31().subscribe(new AConsumerS100S0100000_13(this, 23), C567970M9g.LIZ);
            Intrinsics.checkNotNullExpressionValue(disposableSubscribe, "subscribe(...)");
            this.d.add(disposableSubscribe);
            Context applicationContext = requireSceneContext().getApplicationContext();
            interfaceC568420MAz.kl(new C0LRM(new ALambdaS844S0100000_13(applicationContext, 232)));
            C0MB3 c0mb3 = this.c;
            C547070LQw c547070LQw = new C547070LQw(c0mb3.LIZIZ, c0mb3.LIZ, c0mb3.LIZJ, new ALambdaS833S0100000_2(applicationContext, 217), new ALambdaS538S0200000_13(applicationContext, this, 14), new ALambdaS538S0200000_13(applicationContext, this, 15));
            interfaceC568420MAz.kl(c547070LQw);
            interfaceC568420MAz.Tu(c547070LQw);
            final Activity activityRequireActivity = requireActivity();
            Intrinsics.checkNotNullExpressionValue(activityRequireActivity, "requireActivity(...)");
            interfaceC568420MAz.kl(new InterfaceC546900LQf<InterfaceC568000M9j>(activityRequireActivity) { // from class: X.0MBG
                public final Activity a;

                @Override // X.InterfaceC546900LQf
                public final boolean LIZIZ() {
                    return false;
                }

                @Override // X.InterfaceC546900LQf
                public final void LIZJ() {
                }

                @Override // X.InterfaceC546900LQf
                public final boolean LIZLLL() {
                    return false;
                }

                {
                    Intrinsics.checkNotNullParameter(activityRequireActivity, "activity");
                    this.a = activityRequireActivity;
                }

                @Override // X.InterfaceC546900LQf
                public final Object LJ(InterfaceC568000M9j interfaceC568000M9j, List<? extends InterfaceC568000M9j> list, List<? extends InterfaceC568000M9j> list2, List<? extends InterfaceC568000M9j> list3, boolean z, Continuation continuation) {
                    InterfaceC568000M9j interfaceC568000M9j2 = interfaceC568000M9j;
                    Intrinsics.checkNotNullParameter(interfaceC568000M9j2, "<this>");
                    boolean z2 = false;
                    if (interfaceC568000M9j2.getType() == MediaType.IMAGE) {
                        Activity activity = this.a;
                        float ratioValue = AlbumImageRatio.INSTANCE.getRatioValue();
                        if (ratioValue != -1.0f && (interfaceC568000M9j2.getWidth() > interfaceC568000M9j2.getHeight() * ratioValue || interfaceC568000M9j2.getHeight() > interfaceC568000M9j2.getWidth() * ratioValue)) {
                            if (z) {
                                UIUtils.displayToast(activity, R.string.__res_0x7f1180f8);
                            }
                        } else if (StringsKt__StringsJVMKt.endsWith(FileAdapterUtils.LJIILIIL(interfaceC568000M9j2.getPath(), true), ".gif", true)) {
                            if (z) {
                                UIUtils.displayToast(activity, R.string.__res_0x7f118213);
                            }
                        } else {
                            z2 = true;
                        }
                        return Boxing.boxBoolean(z2);
                    }
                    return Boxing.boxBoolean(true);
                }
            });
            if (this.c.LIZIZ >= 1) {
                Activity activityRequireActivity2 = requireActivity();
                Intrinsics.checkNotNullExpressionValue(activityRequireActivity2, "requireActivity(...)");
                interfaceC568420MAz.kl(new CheckVideoLegalPreValidator(activityRequireActivity2));
                final Activity activityRequireActivity3 = requireActivity();
                Intrinsics.checkNotNullExpressionValue(activityRequireActivity3, "requireActivity(...)");
                interfaceC568420MAz.kl(new InterfaceC546900LQf<InterfaceC568000M9j>(activityRequireActivity3) { // from class: X.0MBF
                    public final Activity a;

                    @Override // X.InterfaceC546900LQf
                    public final boolean LIZIZ() {
                        return false;
                    }

                    @Override // X.InterfaceC546900LQf
                    public final void LIZJ() {
                    }

                    @Override // X.InterfaceC546900LQf
                    public final boolean LIZLLL() {
                        return false;
                    }

                    {
                        Intrinsics.checkNotNullParameter(activityRequireActivity3, "activity");
                        this.a = activityRequireActivity3;
                    }

                    @Override // X.InterfaceC546900LQf
                    public final Object LJ(InterfaceC568000M9j interfaceC568000M9j, List<? extends InterfaceC568000M9j> list, List<? extends InterfaceC568000M9j> list2, List<? extends InterfaceC568000M9j> list3, boolean z, Continuation continuation) {
                        String lowerCase;
                        InterfaceC568000M9j interfaceC568000M9j2 = interfaceC568000M9j;
                        boolean z2 = true;
                        if (C0M9E.LIZLLL(interfaceC568000M9j2) && z) {
                            Activity activity = this.a;
                            String format = interfaceC568000M9j2.getFormat();
                            if (format != null) {
                                Locale ROOT = Locale.ROOT;
                                Intrinsics.checkNotNullExpressionValue(ROOT, "ROOT");
                                lowerCase = format.toLowerCase(ROOT);
                                Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
                            } else {
                                lowerCase = "";
                            }
                            if (!TextUtils.isEmpty(interfaceC568000M9j2.getFormat()) && TextUtils.equals("video/mp4", lowerCase)) {
                                int[] iArr = new int[10];
                                if (VEUtils.getVideoFileInfo(interfaceC568000M9j2.getPath(), iArr) != 0) {
                                    UIUtils.displayToast(activity, R.string.__res_0x7f11b55d);
                                } else {
                                    interfaceC568000M9j2.setWidth(iArr[0]);
                                    interfaceC568000M9j2.setHeight(iArr[1]);
                                    if (iArr[8] != VEConstant$CODEC_ID.AV_CODEC_ID_H264.ordinal() && VEUtils.isCanImport(interfaceC568000M9j2.getPath()) != 0) {
                                        UIUtils.displayToast(activity, R.string.__res_0x7f11b552);
                                    }
                                    return Boxing.boxBoolean(z2);
                                }
                            } else {
                                UIUtils.displayToast(activity, R.string.__res_0x7f11b55b);
                            }
                            z2 = false;
                            return Boxing.boxBoolean(z2);
                        }
                        return Boxing.boxBoolean(true);
                    }
                });
            }
            Activity activityRequireActivity4 = requireActivity();
            Intrinsics.checkNotNullExpressionValue(activityRequireActivity4, "requireActivity(...)");
            interfaceC568420MAz.wV(new C546910LQg(new ALambdaS886S0100000_2(activityRequireActivity4, 202)));
        }
        View viewRequireViewById = requireViewById(R.id.qor);
        Intrinsics.checkNotNullExpressionValue(viewRequireViewById, "requireViewById(...)");
        C568460MBd c568460MBd = new C568460MBd((ViewGroup) viewRequireViewById, this, c568050M9o, new ALambdaS934S0100000_50(this, 143), new ALambdaS897S0100000_13(this, 131));
        Disposable disposableSubscribe2 = c568460MBd.LIZ().subscribe(new Consumer() { // from class: X.0MB4
            @Override // io.reactivex.functions.Consumer
            public final void accept(Object obj) {
                String strLIZIZ;
                int size;
                int size2;
                MutableLiveData mutableLiveDataQ71;
                List list;
                MutableLiveData mutableLiveDataQ712;
                List list2;
                MutableLiveData mutableLiveDataLIZIZ;
                Pair pair;
                C0M99 c0m99;
                InterfaceC568440MBb<C0M99> interfaceC568440MBb = c568050M9o.LJII;
                if (interfaceC568440MBb == null || (mutableLiveDataLIZIZ = interfaceC568440MBb.LIZIZ()) == null || (pair = (Pair) mutableLiveDataLIZIZ.getValue()) == null || (c0m99 = (C0M99) pair.getFirst()) == null || (strLIZIZ = c0m99.LIZIZ()) == null) {
                    strLIZIZ = "";
                }
                InterfaceC568420MAz<InterfaceC568000M9j> interfaceC568420MAz2 = c568050M9o.LJI;
                if (interfaceC568420MAz2 != null && (mutableLiveDataQ712 = interfaceC568420MAz2.Q71()) != null && (list2 = (List) mutableLiveDataQ712.getValue()) != null) {
                    ArrayList arrayList = new ArrayList();
                    for (T t2 : list2) {
                        if (((InterfaceC568000M9j) t2).getType() == MediaType.VIDEO) {
                            arrayList.add(t2);
                        }
                    }
                    size = arrayList.size();
                } else {
                    size = 0;
                }
                InterfaceC568420MAz<InterfaceC568000M9j> interfaceC568420MAz3 = c568050M9o.LJI;
                if (interfaceC568420MAz3 != null && (mutableLiveDataQ71 = interfaceC568420MAz3.Q71()) != null && (list = (List) mutableLiveDataQ71.getValue()) != null) {
                    ArrayList arrayList2 = new ArrayList();
                    for (T t3 : list) {
                        if (((InterfaceC568000M9j) t3).getType() == MediaType.IMAGE) {
                            arrayList2.add(t3);
                        }
                    }
                    size2 = arrayList2.size();
                } else {
                    size2 = 0;
                }
                if (obj instanceof C0MBH) {
                    ECommerceTrackData eCommerceTrackData = this.c.LJII;
                    if (eCommerceTrackData == null) {
                        eCommerceTrackData = new ECommerceTrackData(0);
                    }
                    ECommerceMobHelper.LJIILJJIL(eCommerceTrackData, strLIZIZ, this.c.LJIIIIZZ, size, size2);
                    return;
                }
                if (!(obj instanceof C0MBI)) {
                    return;
                }
                ECommerceTrackData eCommerceTrackData2 = this.c.LJII;
                if (eCommerceTrackData2 == null) {
                    eCommerceTrackData2 = new ECommerceTrackData(0);
                }
                ECommerceMobHelper.LJIILIIL(eCommerceTrackData2, strLIZIZ, this.c.LJIIIIZZ);
            }
        }, C567970M9g.LIZ);
        Intrinsics.checkNotNullExpressionValue(disposableSubscribe2, "subscribe(...)");
        this.d.add(disposableSubscribe2);
        ALambdaS538S0200000_13 aLambdaS538S0200000_13 = new ALambdaS538S0200000_13(this, (ECommerceMediaImportScene) LazyKt__LazyJVMKt.lazy(new ALambdaS844S0100000_13(c568050M9o, 237)), (Lazy<? extends C0MAG<InterfaceC568000M9j>>) 16);
        C0MB1 c0mb1 = new C0MB1();
        Activity activityRequireActivity5 = requireActivity();
        Intrinsics.checkNotNullExpressionValue(activityRequireActivity5, "requireActivity(...)");
        MaterialAndPreviewCombiner materialAndPreviewCombiner = new MaterialAndPreviewCombiner(new ALambdaS844S0100000_13(c568460MBd, 233), new ALambdaS844S0100000_13(c568050M9o, 234), aLambdaS538S0200000_13, c0mb1.LIZ(activityRequireActivity5));
        InterfaceC568410MAy interfaceC568410MAy = c568050M9o.LJ;
        if (interfaceC568410MAy != null) {
            interfaceC568410MAy.hg1();
        }
        materialAndPreviewCombiner.LIZ();
    }

    @Override // X.AbstractC2274651Dts, com.bytedance.scene.Scene
    public final /* bridge */ /* synthetic */ View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        return onCreateView(layoutInflater, viewGroup, bundle);
    }

    @Override // X.AbstractC2274651Dts, com.bytedance.scene.Scene
    public final ViewGroup onCreateView(LayoutInflater inflater, ViewGroup container, Bundle bundle) throws Throwable {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        Intrinsics.checkNotNullParameter(container, "container");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(getLayoutInflater(), R.layout.__res_0x7f0d2db6, container, false);
        Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "null cannot be cast to non-null type android.view.ViewGroup");
        return (ViewGroup) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public ECommerceMediaImportScene(Function1<? super List<? extends InterfaceC568000M9j>, Unit> onConfirm, Function0<Unit> onClose, Function1<? super C0MB3, Unit> function1) {
        Intrinsics.checkNotNullParameter(onConfirm, "onConfirm");
        Intrinsics.checkNotNullParameter(onClose, "onClose");
        this.a = onConfirm;
        this.b = onClose;
        C0MB3 c0mb3 = new C0MB3(null);
        this.c = c0mb3;
        this.d = new CompositeDisposable();
        this.f = new C2134908Hw(new ALambdaS844S0100000_13(this, 238));
        function1.invoke(c0mb3);
    }
}
