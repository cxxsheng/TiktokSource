package com.ss.android.ugc.gamora.editor.v2.sticker.interact2.business.sticker.livetag;

import X.C08VT;
import X.C680150QfK;
import X.C680160QfL;
import X.C680170QfM;
import X.C731290Sfc;
import X.C734710Sl8;
import X.C739550Ssw;
import X.InterfaceC1882870yzK;
import X.InterfaceC383470Ety;
import X.InterfaceC680210QfQ;
import X.InterfaceC732900SiD;
import X.InterfaceC736820SoX;
import X.InterfaceC737570Spk;
import Y.AConsumerS104S0100000_17;
import Y.AOSubscribeS53S1200000_17;
import android.content.Context;
import android.graphics.PointF;
import android.text.TextUtils;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import com.bytedance.als.LogicComponent;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.objectcontainer.ObjectContainer;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.sticker.data.InteractStickerStruct;
import com.ss.android.ugc.aweme.sticker.delegate.IEditDataDelegate;
import com.ss.android.ugc.aweme.sticker.delegate.IPreviewApiDelegate;
import com.ss.android.ugc.gamora.editor.v2.sticker.core.EditStickerAdaptApi;
import com.ss.android.ugc.gamora.editor.v2.sticker.delegate.ASVEEditorDelegate;
import com.ss.android.ugc.gamora.editor.v2.sticker.interact2.business.sticker.livetag.LiveTagStickerComponent;
import com.ss.android.ugc.tools.performance.ALSComponentFirstFrameMonitor$MonitorScene;
import io.reactivex.Observable;
import io.reactivex.schedulers.Schedulers;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.ALambdaS240S0300000_17;
import kotlin.jvm.internal.ALambdaS848S0100000_17;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference0Impl;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;
import org.json.JSONObject;

/* loaded from: classes10.dex */
public final class LiveTagStickerComponent extends LogicComponent<InterfaceC737570Spk> implements InterfaceC737570Spk, InterfaceC680210QfQ, InterfaceC1882870yzK {
    public static final /* synthetic */ KProperty<Object>[] l;
    public final ObjectContainer a;
    public final C680150QfK b;
    public final C680160QfL c;
    public final C680150QfK d;
    public final C680150QfK e;
    public boolean f;
    public InteractStickerStruct g;
    public C739550Ssw h;
    public final Lazy i;
    public final String j;
    public final LiveTagStickerComponent k;

    @Override // com.bytedance.als.LogicComponent
    public final InterfaceC383470Ety getApiComponent() {
        return this.k;
    }

    @Override // X.InterfaceC680210QfQ
    public final ObjectContainer getDiContainer() {
        return this.a;
    }

    @Override // X.InterfaceC1882870yzK
    public final String getForceComponentName() {
        return this.j;
    }

    @Override // X.InterfaceC1882870yzK
    public final ALSComponentFirstFrameMonitor$MonitorScene getForceMonitorScene() {
        return ALSComponentFirstFrameMonitor$MonitorScene.EDIT_PAGE;
    }

    @Override // X.InterfaceC738860Srp
    public List<String> LLJ() {
        return CollectionsKt__CollectionsKt.emptyList();
    }

    public final InterfaceC732900SiD s0() {
        return (InterfaceC732900SiD) this.d.getValue(this, l[2]);
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(LiveTagStickerComponent.class, "previewApi", "getPreviewApi()Lcom/ss/android/ugc/aweme/sticker/delegate/IPreviewApiDelegate;", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(LiveTagStickerComponent.class, "editStickerAdaptApi", "getEditStickerAdaptApi()Lcom/ss/android/ugc/gamora/editor/v2/sticker/core/EditStickerAdaptApi;", 0);
        Reflection.property1(propertyReference1Impl2);
        PropertyReference1Impl propertyReference1Impl3 = new PropertyReference1Impl(LiveTagStickerComponent.class, "editor", "getEditor()Lcom/ss/android/ugc/aweme/sticker/delegate/IASVEEditorDelegate;", 0);
        Reflection.property1(propertyReference1Impl3);
        PropertyReference1Impl propertyReference1Impl4 = new PropertyReference1Impl(LiveTagStickerComponent.class, "editData", "getEditData()Lcom/ss/android/ugc/aweme/sticker/delegate/IEditDataDelegate;", 0);
        Reflection.property1(propertyReference1Impl4);
        l = new KProperty[]{propertyReference1Impl, propertyReference1Impl2, propertyReference1Impl3, propertyReference1Impl4};
    }

    public LiveTagStickerComponent(ObjectContainer diContainer) {
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        this.a = diContainer;
        this.b = C680170QfM.LIZ(diContainer, IPreviewApiDelegate.class);
        this.c = C680170QfM.LIZIZ(diContainer, EditStickerAdaptApi.class);
        this.d = C680170QfM.LIZ(diContainer, InterfaceC732900SiD.class);
        this.e = C680170QfM.LIZ(diContainer, IEditDataDelegate.class);
        this.i = LazyKt__LazyJVMKt.lazy(new ALambdaS848S0100000_17(this, 1221));
        this.j = "LiveTagStickerComponent";
        this.k = this;
    }

    @Override // X.InterfaceC738860Srp
    public final List<InteractStickerStruct> LLILLIZIL(Function2<? super PointF, ? super C734710Sl8, ? extends PointF> sizeConfig, Function2<? super PointF, ? super C734710Sl8, ? extends PointF> coordinateConfig) {
        Intrinsics.checkNotNullParameter(sizeConfig, "sizeConfig");
        Intrinsics.checkNotNullParameter(coordinateConfig, "coordinateConfig");
        InteractStickerStruct interactStickerStruct = this.g;
        if (interactStickerStruct == null) {
            return CollectionsKt__CollectionsKt.emptyList();
        }
        Intrinsics.checkNotNull(interactStickerStruct);
        return CollectionsKt__CollectionsKt.arrayListOf(interactStickerStruct);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // X.InterfaceC737570Spk
    public final void bd0(final Context context, final InteractStickerStruct interactStickerStruct) {
        final String str;
        MutableLiveData mutableLiveDataAk;
        Pair pair;
        C731290Sfc c731290Sfc;
        Intrinsics.checkNotNullParameter(context, "context");
        C680160QfL c680160QfL = this.c;
        KProperty<?>[] kPropertyArr = l;
        EditStickerAdaptApi editStickerAdaptApi = (EditStickerAdaptApi) c680160QfL.getValue(this, kPropertyArr[1]);
        if (editStickerAdaptApi == null || (mutableLiveDataAk = editStickerAdaptApi.Ak()) == null || (pair = (Pair) mutableLiveDataAk.getValue()) == null || (c731290Sfc = (C731290Sfc) pair.getFirst()) == null || (str = c731290Sfc.LIZJ) == null) {
            str = "";
        }
        LiveData liveDataTd = ((IPreviewApiDelegate) this.b.getValue(this, kPropertyArr[0])).Td(str);
        if (liveDataTd != null) {
            liveDataTd.observe(this, new C08VT() { // from class: X.0Ssv
                @Override // androidx.lifecycle.Observer
                public final void onChanged(Object obj) {
                    C739570Ssy c739570Ssy;
                    int i;
                    int i2;
                    int i3;
                    InterfaceC739630St4 interfaceC739630St4;
                    InterfaceC739630St4 interfaceC739630St42;
                    InterfaceC727550SZa interfaceC727550SZaLIZ;
                    InterfaceC727550SZa interfaceC727550SZaLIZ2;
                    String str2 = (String) obj;
                    LiveTagStickerComponent liveTagStickerComponent = this.a;
                    String str3 = str;
                    liveTagStickerComponent.getClass();
                    if (TextUtils.isEmpty(str2)) {
                        c739570Ssy = new C739570Ssy(-1.0f, -1.0f, -1.0f, -1.0f, -1.0f, -1.0f, -1);
                    } else {
                        try {
                            JSONObject jSONObject = new JSONObject(str2);
                            JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("nickLabel");
                            float fOptDouble = (float) jSONObjectOptJSONObject.optDouble("x", -1.0d);
                            float fOptDouble2 = (float) jSONObjectOptJSONObject.optDouble("y", -1.0d);
                            float fOptDouble3 = (float) jSONObject.optDouble("totalWidth", -1.0d);
                            float fOptDouble4 = (float) jSONObject.optDouble("totalHeight", -1.0d);
                            float fOptDouble5 = (float) jSONObjectOptJSONObject.optDouble("originalHeight", -1.0d);
                            float fOptDouble6 = (float) jSONObjectOptJSONObject.optDouble("marginBottom", 0.0d);
                            float fOptDouble7 = (float) jSONObject.optDouble("titleHeight", 0.0d);
                            int iOptInt = jSONObject.optInt("curType", -1);
                            C736350Snm.LIZ.getClass();
                            int iLJIIJJI = C736350Snm.LJIIJJI(null);
                            int iLJII = C736350Snm.LJII(null);
                            if (liveTagStickerComponent.s0() instanceof ASVEEditorDelegate) {
                                i = liveTagStickerComponent.s0().LJIILIIL(str3).width;
                            } else {
                                i = iLJIIJJI;
                            }
                            if (liveTagStickerComponent.s0() instanceof ASVEEditorDelegate) {
                                i2 = liveTagStickerComponent.s0().LJIILIIL(str3).height;
                            } else {
                                i2 = iLJII;
                            }
                            float f = i2;
                            float f2 = iLJII;
                            c739570Ssy = new C739570Ssy((fOptDouble3 / i) * iLJIIJJI, (fOptDouble4 / f) * f2, fOptDouble, (fOptDouble2 / f) * f2, ((fOptDouble5 / f) * f2) + ((fOptDouble6 / f) * f2), (fOptDouble7 / f) * f2, iOptInt);
                        } catch (Exception e) {
                            CatcherTrace.reportThrowable(e, "c.s.a.u.ga.ed.v2.st.int9.bu.st.livetag.LiveTagStickerComponent", "parseStickerOffset", "java/lang/Exception", ProfileManager.VERSION);
                            c739570Ssy = new C739570Ssy(-1.0f, -1.0f, -1.0f, -1.0f, -1.0f, -1.0f, -1);
                        }
                    }
                    this.a.getClass();
                    if (c739570Ssy.LIZ != -1.0f && c739570Ssy.LJ != -1.0f) {
                        LiveTagStickerComponent liveTagStickerComponent2 = this.a;
                        if (!liveTagStickerComponent2.f) {
                            liveTagStickerComponent2.g = interactStickerStruct;
                            Context context2 = context;
                            LiveTagStickerComponent liveTagStickerComponent3 = this.a;
                            C680150QfK c680150QfK = liveTagStickerComponent3.e;
                            KProperty<?>[] kPropertyArr2 = LiveTagStickerComponent.l;
                            final InterfaceC736820SoX interfaceC736820SoXLJLLL = ((IEditDataDelegate) c680150QfK.getValue(liveTagStickerComponent3, kPropertyArr2[3])).LJLLL();
                            PropertyReference0Impl propertyReference0Impl = new PropertyReference0Impl(interfaceC736820SoXLJLLL) { // from class: com.ss.android.ugc.gamora.editor.v2.sticker.interact2.business.sticker.livetag.LiveTagStickerComponent$addSticker$1$1
                                @Override // kotlin.jvm.internal.PropertyReference0Impl, kotlin.reflect.KProperty0
                                public Object get() {
                                    return ((InterfaceC736820SoX) this.receiver).getScale();
                                }
                            };
                            LiveTagStickerComponent liveTagStickerComponent4 = this.a;
                            InteractStickerStruct interactStickerStruct2 = liveTagStickerComponent4.g;
                            InterfaceC732900SiD interfaceC732900SiDS0 = liveTagStickerComponent4.s0();
                            LiveTagStickerComponent liveTagStickerComponent5 = this.a;
                            C739550Ssw c739550Ssw = new C739550Ssw(context2, propertyReference0Impl, interactStickerStruct2, interfaceC732900SiDS0, (IPreviewApiDelegate) liveTagStickerComponent5.b.getValue(liveTagStickerComponent5, kPropertyArr2[0]));
                            LiveTagStickerComponent liveTagStickerComponent6 = this.a;
                            liveTagStickerComponent6.f = true;
                            InterfaceC739580Ssz interfaceC739580Ssz = (InterfaceC739580Ssz) liveTagStickerComponent6.i.getValue();
                            if (interfaceC739580Ssz != null) {
                                interfaceC739580Ssz.H0(c739550Ssw);
                            }
                            InterfaceC739630St4 interfaceC739630St43 = c739550Ssw.LJFF;
                            if (interfaceC739630St43 != null && (interfaceC727550SZaLIZ2 = interfaceC739630St43.LIZ()) != null) {
                                Observable observableCreate = Observable.create(new AOSubscribeS53S1200000_17(interfaceC727550SZaLIZ2.LIZ(), c739550Ssw.LIZ, c739550Ssw, 0));
                                Intrinsics.checkNotNullExpressionValue(observableCreate, "create(...)");
                                observableCreate.subscribeOn(Schedulers.io()).subscribe(new AConsumerS104S0100000_17(new ALambdaS240S0300000_17(c739550Ssw, c739570Ssy, interfaceC727550SZaLIZ2, 259), 44));
                            }
                            liveTagStickerComponent2.h = c739550Ssw;
                            return;
                        }
                        C739550Ssw c739550Ssw2 = liveTagStickerComponent2.h;
                        if (c739550Ssw2 == null || c739550Ssw2.LJIIZILJ == null || (i3 = c739570Ssy.LJI) == -1 || i3 == c739550Ssw2.LJIILLIIL || (interfaceC739630St4 = c739550Ssw2.LJFF) == null || interfaceC739630St4.LIZ() == null || (interfaceC739630St42 = c739550Ssw2.LJFF) == null || (interfaceC727550SZaLIZ = interfaceC739630St42.LIZ()) == null) {
                            return;
                        }
                        Pair<Float, Float> pairLIZIZ = interfaceC727550SZaLIZ.LIZIZ();
                        c739550Ssw2.LJIILJJIL = c739570Ssy.LJ;
                        c739550Ssw2.LJIILLIIL = c739570Ssy.LJI;
                        float f3 = c739570Ssy.LIZLLL;
                        float fDip2Px = UIUtils.dip2Px(c739550Ssw2.LIZ, 12.0f);
                        Intrinsics.checkNotNull(c739550Ssw2.LJIIZILJ);
                        c739550Ssw2.LJII = (f3 - ((fDip2Px + (r0.LIZJ / 2)) * c739550Ssw2.LJIIJJI)) / pairLIZIZ.getSecond().floatValue();
                        c739550Ssw2.LJIILL = c739570Ssy.LJFF;
                        if (TextUtils.isEmpty(c739550Ssw2.LJIILIIL)) {
                            return;
                        }
                        InterfaceC732900SiD interfaceC732900SiD = c739550Ssw2.LIZLLL;
                        String str4 = c739550Ssw2.LJIILIIL;
                        Intrinsics.checkNotNull(str4);
                        interfaceC732900SiD.LJJIJLIJ(str4, "", null, Float.valueOf(c739550Ssw2.LJII));
                        c739550Ssw2.LJFF();
                    }
                }
            });
        }
    }

    @Override // X.InterfaceC738860Srp
    public final List<InteractStickerStruct> LLLLLL(String packUuid, Function2<? super PointF, ? super C734710Sl8, ? extends PointF> sizeConfig, Function2<? super PointF, ? super C734710Sl8, ? extends PointF> coordinateConfig) {
        Intrinsics.checkNotNullParameter(packUuid, "packUuid");
        Intrinsics.checkNotNullParameter(sizeConfig, "sizeConfig");
        Intrinsics.checkNotNullParameter(coordinateConfig, "coordinateConfig");
        return LLILLIZIL(sizeConfig, coordinateConfig);
    }
}
