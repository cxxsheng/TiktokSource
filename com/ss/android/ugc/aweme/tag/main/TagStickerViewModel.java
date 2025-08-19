package com.ss.android.ugc.aweme.tag.main;

import X.AbstractC2201941Azt;
import X.C0G0D;
import X.C0T0M;
import X.C0TMS;
import X.C1385200m2d;
import X.C1G4Y;
import X.C2318551FiU;
import X.C693740R2z;
import X.C728380Sav;
import X.C728390Saw;
import X.C742760Sy7;
import X.C742870SyI;
import X.C743150Syk;
import X.InterfaceC719780S5d;
import X.InterfaceC726790SWc;
import X.InterfaceC742690Sy0;
import X.InterfaceC742720Sy3;
import X.InterfaceC742730Sy4;
import Y.AConsumerS104S0100000_17;
import android.content.Context;
import android.graphics.Point;
import android.graphics.PointF;
import android.graphics.RectF;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.FrameLayout;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.MutableLiveData;
import com.GlobalProxyLancet;
import com.bytedance.jedi.arch.JediViewModel;
import com.bytedance.jedi.arch.State;
import com.ss.android.ugc.aweme.graphics.ScaleRectF;
import com.ss.android.ugc.aweme.shortvideo.edit.infosticker.interact.InteractTrackPage;
import com.ss.android.ugc.aweme.shortvideo.edit.infosticker.interact.MainBusinessContext;
import com.ss.android.ugc.aweme.sticker.data.InteractStickerStruct;
import com.ss.android.ugc.aweme.sticker.data.NormalTrackTimeStamp;
import com.ss.android.ugc.aweme.tag.controller.TagStickerController;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import io.reactivex.schedulers.Schedulers;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.AFLambdaS373S0000000_17;
import kotlin.jvm.internal.ALambdaS901S0100000_17;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes10.dex */
public final class TagStickerViewModel extends JediViewModel<TagStickerState> implements InterfaceC719780S5d, InterfaceC742690Sy0<C1385200m2d, C2318551FiU>, LifecycleOwner {
    public final Lifecycle a;
    public boolean b;
    public InterfaceC742730Sy4 c;
    public TagStickerController d;
    public final InterfaceC742720Sy3 e;
    public final CompositeDisposable f;
    public final MutableLiveData<RectF> g;
    public final MutableLiveData<List<InteractStickerStruct>> h;
    public Disposable i;

    @Override // X.InterfaceC742690Sy0
    public final InterfaceC742730Sy4 getCurrentItem() {
        return this.c;
    }

    @Override // androidx.lifecycle.LifecycleOwner
    public final Lifecycle getLifecycle() {
        return this.a;
    }

    @Override // X.InterfaceC719780S5d
    public final boolean l51() {
        return this.b;
    }

    @Override // X.InterfaceC719780S5d
    public final void LJJIJLIJ() {
        TagStickerController tagStickerController = this.d;
        if (tagStickerController != null) {
            tagStickerController.LJJIJLIJ();
        }
    }

    @Override // X.InterfaceC719780S5d
    public final void tD0() {
        TagStickerController tagStickerController = this.d;
        if (tagStickerController != null) {
            tagStickerController.LJJJJZ();
        }
    }

    @Override // X.InterfaceC719780S5d
    public final void HC() {
        this.b = false;
        setState(AFLambdaS373S0000000_17.get$arr$(91));
    }

    @Override // X.InterfaceC742690Sy0
    public final int LJJJJLI() {
        InterfaceC742730Sy4 interfaceC742730Sy4 = this.c;
        if (interfaceC742730Sy4 != null) {
            return interfaceC742730Sy4.LJJJJLI();
        }
        return 0;
    }

    @Override // X.InterfaceC719780S5d
    public final void Vg() {
        this.b = true;
        setState(AFLambdaS373S0000000_17.get$arr$(92));
    }

    @Override // X.InterfaceC719780S5d
    public final List<C742760Sy7> Xs() {
        List<C742760Sy7> listLJIL;
        TagStickerController tagStickerController = this.d;
        if (tagStickerController == null || (listLJIL = tagStickerController.LJIL()) == null) {
            return CollectionsKt__CollectionsKt.emptyList();
        }
        return listLJIL;
    }

    @Override // X.InterfaceC742690Sy0
    public final ScaleRectF c90() {
        InterfaceC742730Sy4 interfaceC742730Sy4 = this.c;
        if (interfaceC742730Sy4 != null) {
            return interfaceC742730Sy4.B6();
        }
        return null;
    }

    @Override // com.bytedance.jedi.arch.JediViewModel
    public final State defaultState() {
        return new TagStickerState(new C693740R2z(), null);
    }

    @Override // com.bytedance.jedi.arch.JediViewModel, androidx.lifecycle.ViewModel
    public final void onCleared() {
        super.onCleared();
        this.f.dispose();
    }

    @Override // X.InterfaceC742690Sy0
    public final View pf() {
        InterfaceC742730Sy4 interfaceC742730Sy4 = this.c;
        if (interfaceC742730Sy4 != null) {
            return interfaceC742730Sy4.pf();
        }
        return null;
    }

    @Override // X.InterfaceC719780S5d
    public final void rZ() {
        TagStickerController tagStickerController = this.d;
        if (tagStickerController != null) {
            tagStickerController.LJJIJLIJ();
            MainBusinessContext mainBusinessContext = tagStickerController.f12886t.getMainBusinessContext();
            List<C742870SyI> mStickerViewList = tagStickerController.j;
            Intrinsics.checkNotNullExpressionValue(mStickerViewList, "mStickerViewList");
            ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(mStickerViewList, 10));
            Iterator it = ((ArrayList) mStickerViewList).iterator();
            while (it.hasNext()) {
                C742870SyI c742870SyI = (C742870SyI) it.next();
                Intrinsics.checkNotNull(c742870SyI, "null cannot be cast to non-null type com.ss.android.ugc.aweme.tag.widget.tagView.TagStickerView");
                arrayList.add(c742870SyI.getInteractStickerStruct());
            }
            tagStickerController.f12886t.setMainBusinessData(C0TMS.LJIJI(mainBusinessContext, CollectionsKt___CollectionsKt.reversed(arrayList), InteractTrackPage.TRACK_PAGE_EDIT));
        }
    }

    @Override // X.InterfaceC719780S5d
    public final void bV(InterfaceC742730Sy4 interfaceC742730Sy4) {
        this.c = interfaceC742730Sy4;
    }

    @Override // X.InterfaceC719780S5d
    public final void i21(ScaleRectF scaleRectF) {
        this.g.setValue(scaleRectF);
    }

    @Override // X.InterfaceC719780S5d
    public final void kg0(List<? extends InteractStickerStruct> structs) {
        Intrinsics.checkNotNullParameter(structs, "structs");
        this.h.setValue(structs);
    }

    @Override // X.InterfaceC719780S5d
    public final void n11(InterfaceC726790SWc gestureService) {
        Intrinsics.checkNotNullParameter(gestureService, "gestureService");
        setState(new ALambdaS901S0100000_17(gestureService, 251));
    }

    @Override // X.InterfaceC719780S5d
    public final void ZE0(int i) {
        List<C742760Sy7> listLJIL;
        Integer num;
        TagStickerController tagStickerController = this.d;
        if (tagStickerController != null && (listLJIL = tagStickerController.LJIL()) != null) {
            for (C742870SyI c742870SyI : listLJIL) {
                InteractStickerStruct interactStickerStruct = c742870SyI.getInteractStickerStruct();
                if (interactStickerStruct != null && (num = interactStickerStruct.imageIndex) != null && num.intValue() == i) {
                    tagStickerController.LJIILIIL(c742870SyI);
                }
            }
        }
    }

    @Override // X.InterfaceC719780S5d
    public final void CF(int i) {
        List<C742760Sy7> listLJIL;
        Integer numValueOf;
        TagStickerController tagStickerController = this.d;
        if (tagStickerController != null && (listLJIL = tagStickerController.LJIL()) != null) {
            for (int size = listLJIL.size() - 1; -1 < size; size--) {
                C742760Sy7 c742760Sy7 = listLJIL.get(size);
                Integer num = c742760Sy7.getInteractStickerStruct().imageIndex;
                if (num != null && num.intValue() == i) {
                    if (c742760Sy7.getParent() != null) {
                        ViewParent parent = c742760Sy7.getParent();
                        Intrinsics.checkNotNull(parent, "null cannot be cast to non-null type android.view.ViewGroup");
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView((ViewGroup) parent, c742760Sy7);
                    }
                    ((ArrayList) tagStickerController.j).remove(c742760Sy7);
                } else if (C0G0D.LJI(c742760Sy7.getInteractStickerStruct().imageIndex) > i) {
                    InteractStickerStruct interactStickerStruct = c742760Sy7.getInteractStickerStruct();
                    if (c742760Sy7.getInteractStickerStruct().imageIndex != null) {
                        numValueOf = Integer.valueOf(r0.intValue() - 1);
                    } else {
                        numValueOf = null;
                    }
                    interactStickerStruct.imageIndex = numValueOf;
                }
            }
        }
    }

    @Override // X.InterfaceC719780S5d
    public final void I90(RectF rectF, boolean z) {
        Intrinsics.checkNotNullParameter(rectF, "rectF");
        TagStickerController tagStickerController = this.d;
        if (tagStickerController != null) {
            tagStickerController.LJJIII(rectF, z);
        }
    }

    @Override // X.InterfaceC719780S5d
    public final void VP0(InterfaceC742730Sy4 item, FrameLayout frameLayout) {
        Intrinsics.checkNotNullParameter(item, "item");
        Intrinsics.checkNotNullParameter(frameLayout, "frameLayout");
        this.c = item;
        TagStickerController tagStickerController = this.d;
        if (tagStickerController != null) {
            tagStickerController.b = frameLayout;
        }
    }

    public TagStickerViewModel(C743150Syk config, Lifecycle lifecycle) {
        Intrinsics.checkNotNullParameter(config, "config");
        Intrinsics.checkNotNullParameter(lifecycle, "lifecycle");
        this.a = lifecycle;
        this.e = config.LIZ.LJI();
        this.f = new CompositeDisposable();
        this.g = new MutableLiveData<>();
        this.h = new MutableLiveData<>();
    }

    @Override // X.InterfaceC719780S5d
    public final void cW0(int i, int i2) {
        List<C742760Sy7> listLJIL;
        TagStickerController tagStickerController = this.d;
        if (tagStickerController != null && (listLJIL = tagStickerController.LJIL()) != null) {
            Iterator<T> it = listLJIL.iterator();
            while (it.hasNext()) {
                InteractStickerStruct interactStickerStruct = ((C742870SyI) it.next()).getInteractStickerStruct();
                if (interactStickerStruct != null) {
                    int iLJI = C0G0D.LJI(interactStickerStruct.imageIndex);
                    int i3 = i + 1;
                    if (iLJI < i2 + 1 && i3 <= iLJI) {
                        interactStickerStruct.imageIndex = Integer.valueOf(iLJI - 1);
                    } else if (i2 <= iLJI && iLJI < i) {
                        interactStickerStruct.imageIndex = Integer.valueOf(iLJI + 1);
                    } else if (iLJI == i) {
                        interactStickerStruct.imageIndex = Integer.valueOf(i2);
                    }
                }
            }
        }
    }

    @Override // X.InterfaceC742690Sy0
    public final void td1(boolean z, C0T0M<C1385200m2d> userListRequestCallback) {
        Intrinsics.checkNotNullParameter(userListRequestCallback, "userListRequestCallback");
        this.f.add(this.e.LIZ(z).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS104S0100000_17(new ALambdaS901S0100000_17(userListRequestCallback, (C0T0M<C1385200m2d>) 245), 13), new AConsumerS104S0100000_17(new ALambdaS901S0100000_17(userListRequestCallback, (C0T0M<C1385200m2d>) 246), 13)));
    }

    @Override // X.InterfaceC742690Sy0
    public final void Hq(String keyword, String recommendStrategy, C0T0M<C2318551FiU> requestCallback) {
        String strLJIJ;
        Intrinsics.checkNotNullParameter(keyword, "keyword");
        Intrinsics.checkNotNullParameter(recommendStrategy, "recommendStrategy");
        Intrinsics.checkNotNullParameter(requestCallback, "requestCallback");
        InterfaceC742720Sy3 interfaceC742720Sy3 = this.e;
        TagStickerController tagStickerController = this.d;
        if (tagStickerController == null || (strLJIJ = tagStickerController.LJIJ()) == null) {
            strLJIJ = "";
        }
        this.f.add(interfaceC742720Sy3.LIZIZ(keyword, recommendStrategy, strLJIJ).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS104S0100000_17(new ALambdaS901S0100000_17(requestCallback, (C0T0M<C1385200m2d>) 247), 13), new AConsumerS104S0100000_17(new ALambdaS901S0100000_17(requestCallback, (C0T0M<C1385200m2d>) 248), 13)));
    }

    @Override // X.InterfaceC742690Sy0
    public final void m11(String keyword, boolean z, C1G4Y callback) {
        Disposable disposable;
        Intrinsics.checkNotNullParameter(keyword, "keyword");
        Intrinsics.checkNotNullParameter(callback, "callback");
        Disposable disposable2 = this.i;
        if (disposable2 != null && !disposable2.isDisposed() && (disposable = this.i) != null) {
            disposable.dispose();
        }
        Disposable disposableSubscribe = this.e.LIZJ(keyword, z).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS104S0100000_17(new ALambdaS901S0100000_17(callback, (C0T0M<C1385200m2d>) 249), 13), new AConsumerS104S0100000_17(new ALambdaS901S0100000_17(callback, (C0T0M<C1385200m2d>) 250), 13));
        this.i = disposableSubscribe;
        CompositeDisposable compositeDisposable = this.f;
        Intrinsics.checkNotNull(disposableSubscribe);
        compositeDisposable.add(disposableSubscribe);
    }

    @Override // X.InterfaceC719780S5d
    public final void MZ0(View view, AbstractC2201941Azt curItem, RectF nativeRect) {
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(curItem, "curItem");
        Intrinsics.checkNotNullParameter(nativeRect, "nativeRect");
        TagStickerController tagStickerController = this.d;
        if (tagStickerController != null) {
            C742760Sy7 view2 = (C742760Sy7) view;
            Intrinsics.checkNotNullParameter(view2, "view");
            View view3 = curItem.getView();
            Intrinsics.checkNotNull(view3, "null cannot be cast to non-null type android.view.ViewGroup");
            ViewGroup viewGroup = (ViewGroup) view3;
            if (view2.getParent() != null) {
                ViewParent parent = view2.getParent();
                Intrinsics.checkNotNull(parent, "null cannot be cast to non-null type android.view.ViewGroup");
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView((ViewGroup) parent, view2);
            }
            C728380Sav c728380Sav = tagStickerController.l;
            if (c728380Sav != null) {
                view2.setBorderLine(c728380Sav);
            }
            viewGroup.addView(view2);
            NormalTrackTimeStamp normalTrackTimeStampLJ = C0TMS.LJ(view2.getInteractStickerStruct());
            PointF tagAnchorPoint = view2.getTagAnchorPoint();
            PointF pointF = new PointF(normalTrackTimeStampLJ.getX(), normalTrackTimeStampLJ.getY());
            new Point().set((int) ((nativeRect.width() * pointF.x) + nativeRect.left), (int) ((nativeRect.height() * pointF.y) + nativeRect.top));
            view2.getContentView().setX(r4.x - tagAnchorPoint.x);
            view2.getContentView().setY(r4.y - tagAnchorPoint.y);
            view2.getContentView().invalidate();
            view2.LJJIII();
        }
    }

    @Override // X.InterfaceC719780S5d
    public final void HE0(RectF rectF, FrameLayout frameLayout, int i, boolean z) {
        Intrinsics.checkNotNullParameter(rectF, "rectF");
        Intrinsics.checkNotNullParameter(frameLayout, "frameLayout");
        TagStickerController tagStickerController = this.d;
        if (tagStickerController != null) {
            tagStickerController.LJJIJLIJ();
            Integer numLJIJI = tagStickerController.LJIJI();
            if (numLJIJI != null && numLJIJI.intValue() == i && z) {
                Context mActivity = tagStickerController.p;
                Intrinsics.checkNotNullExpressionValue(mActivity, "mActivity");
                tagStickerController.l = new C728390Saw(mActivity, rectF, tagStickerController.f);
            }
            if (tagStickerController.l != null) {
                List<C742870SyI> mStickerViewList = tagStickerController.j;
                Intrinsics.checkNotNullExpressionValue(mStickerViewList, "mStickerViewList");
                Iterator it = ((ArrayList) mStickerViewList).iterator();
                while (it.hasNext()) {
                    C742870SyI c742870SyI = (C742870SyI) it.next();
                    Intrinsics.checkNotNull(c742870SyI, "null cannot be cast to non-null type com.ss.android.ugc.aweme.tag.widget.tagView.TagStickerView");
                    C742760Sy7 c742760Sy7 = (C742760Sy7) c742870SyI;
                    Integer position = c742760Sy7.getPosition();
                    if (position != null && position.intValue() == i && z) {
                        C728380Sav mBorderLineView = tagStickerController.l;
                        Intrinsics.checkNotNullExpressionValue(mBorderLineView, "mBorderLineView");
                        c742760Sy7.setBorderLine(mBorderLineView);
                    }
                }
                Integer numLJIJI2 = tagStickerController.LJIJI();
                if (numLJIJI2 != null && numLJIJI2.intValue() == i && z) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(frameLayout, tagStickerController.l);
                    frameLayout.addView(tagStickerController.l);
                }
            }
        }
    }
}
