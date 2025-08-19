package com.ss.android.ugc.gamora.editor.toolbar;

import X.C0R66;
import X.C0S90;
import X.C0S91;
import X.C0UCM;
import X.C411830Fyc;
import X.C677770QbU;
import X.C680150QfK;
import X.C719970S5w;
import X.C722400SFf;
import Y.AConsumerS104S0100000_17;
import android.app.Activity;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.view.View;
import androidx.activity.ComponentActivity;
import androidx.core.content.ContextCompat;
import com.bytedance.jedi.arch.SubscriptionConfig;
import com.bytedance.objectcontainer.ObjectContainer;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.shortvideo.edit.VideoPublishEditModel;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import kotlin.Unit;
import kotlin.jvm.internal.AFLambdaS413S0000000_53;
import kotlin.jvm.internal.ALambdaS901S0100000_17;
import kotlin.jvm.internal.ALambdaS953S0100000_16;
import kotlin.jvm.internal.ALambdaS954S0100000_17;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.reflect.KProperty;

/* loaded from: classes10.dex */
public final class SimpleModeTitleBarScene extends EditTitlebarScene {
    @Override // com.ss.android.ugc.gamora.editor.toolbar.EditTitlebarScene
    public final void LLJLLIL() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new C0S91(1, R.drawable.__res_0x7f0830f6, R.string.__res_0x7f1160bd, false, 16));
        arrayList.add(new C0S91(3, R.drawable.__res_0x7f0830f8, R.string.__res_0x7f11b8d3, false, 16));
        arrayList.add(new C0S91(4, R.drawable.__res_0x7f0830f7, R.string.__res_0x7f1185e8, false, 16));
        arrayList.add(new C0S91(5, R.drawable.__res_0x7f0830f5, R.string.__res_0x7f113083, false, 16));
        LLJJJIL().gl1(arrayList);
    }

    @Override // com.ss.android.ugc.gamora.editor.toolbar.EditTitlebarScene
    public final void LLJLLL() {
        EditToolbarHelper editToolbarHelper = this.y;
        if (editToolbarHelper != null) {
            editToolbarHelper.LIZ();
        }
        Activity activity = getActivity();
        Intrinsics.checkNotNull(activity, "null cannot be cast to non-null type androidx.fragment.app.FragmentActivity");
        EditToolbarHelper editToolbarHelper2 = new EditToolbarHelper(C0R66.LJIIIZ(this, (ComponentActivity) activity), LLJJJIL(), (C0UCM) this.g.getValue(this, EditTitlebarScene.D[1]));
        editToolbarHelper2.LJIIIIZZ(this.v);
        editToolbarHelper2.LJII(this.w);
        editToolbarHelper2.LJ(this.v);
        editToolbarHelper2.LIZLLL(this.w);
        editToolbarHelper2.LJI(this.v);
        editToolbarHelper2.LJFF(this.w);
        this.y = editToolbarHelper2;
        selectNonNullSubscribe(LLJJJIL(), new PropertyReference1Impl() { // from class: com.ss.android.ugc.gamora.editor.toolbar.SimpleModeTitleBarScene$initToolbarItemObserver$1
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((EditToolbarState) obj).getPromptTitleBarViewMap();
            }
        }, new SubscriptionConfig(), new ALambdaS954S0100000_17(this, 137));
        View view = (View) ((LinkedHashMap) this.v).get(1);
        if (view != null) {
            editToolbarHelper2.LIZJ(this, (C677770QbU) view);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SimpleModeTitleBarScene(ObjectContainer diContainer) {
        super(diContainer, null);
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
    }

    @Override // com.ss.android.ugc.gamora.editor.toolbar.EditTitlebarScene, com.bytedance.scene.Scene
    public final void onViewCreated(View view, Bundle bundle) {
        boolean z;
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        subscribeEvent(LLJJJIL(), new PropertyReference1Impl() { // from class: com.ss.android.ugc.gamora.editor.toolbar.SimpleModeTitleBarScene.onViewCreated.1
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((EditToolbarState) obj).getChooseMusicHighlightAnim();
            }
        }, new SubscriptionConfig(), new ALambdaS953S0100000_16(this, 116));
        Activity activityRequireActivity = requireActivity();
        Intrinsics.checkNotNullExpressionValue(activityRequireActivity, "requireActivity(...)");
        C0S90 c0s90 = new C0S90(activityRequireActivity, this.a, LLJJJIL());
        C680150QfK c680150QfK = c0s90.e;
        KProperty<?>[] kPropertyArr = C0S90.h;
        if (C719970S5w.LIZ((VideoPublishEditModel) c680150QfK.getValue(c0s90, kPropertyArr[0]))) {
            EditToolbarViewModel editToolbarViewModel = c0s90.c;
            Drawable drawable = ContextCompat.getDrawable(c0s90.a, EditToolbarIconProvider.LIZ(1, 1));
            Intrinsics.checkNotNull(drawable);
            editToolbarViewModel.cl1(drawable);
            c0s90.c.el1(true);
        } else {
            StaticImageVideoAutoMusicLoader staticImageVideoAutoMusicLoader = (StaticImageVideoAutoMusicLoader) c0s90.f.getValue(c0s90, kPropertyArr[1]);
            synchronized (staticImageVideoAutoMusicLoader) {
                z = staticImageVideoAutoMusicLoader.LIZ;
            }
            if (z) {
                c0s90.c.dl1(true);
                EditToolbarViewModel editToolbarViewModel2 = c0s90.c;
                Drawable drawable2 = ContextCompat.getDrawable(c0s90.a, EditToolbarIconProvider.LIZ(1, 2));
                Intrinsics.checkNotNull(drawable2);
                editToolbarViewModel2.cl1(drawable2);
                c0s90.c.el1(false);
            } else {
                EditToolbarViewModel editToolbarViewModel3 = c0s90.c;
                Drawable drawable3 = ContextCompat.getDrawable(c0s90.a, EditToolbarIconProvider.LIZ(1, 2));
                Intrinsics.checkNotNull(drawable3);
                editToolbarViewModel3.cl1(drawable3);
                c0s90.c.el1(false);
            }
        }
        if (c0s90.d) {
            EditToolbarViewModel editToolbarViewModel4 = c0s90.c;
            editToolbarViewModel4.getClass();
            editToolbarViewModel4.setState(AFLambdaS413S0000000_53.get$arr$(354));
            editToolbarViewModel4.e.setValue(Unit.INSTANCE);
        }
        if (((StaticImageVideoAutoMusicLoader) c0s90.f.getValue(c0s90, kPropertyArr[1])).LJI((VideoPublishEditModel) c0s90.e.getValue(c0s90, kPropertyArr[0]))) {
            Observable<C722400SFf<C411830Fyc>> observableObserveOn = ((StaticImageVideoAutoMusicLoader) c0s90.f.getValue(c0s90, kPropertyArr[1])).LJI.observeOn(AndroidSchedulers.mainThread());
            Intrinsics.checkNotNullExpressionValue(observableObserveOn, "observeOn(...)");
            Disposable disposableSubscribe = observableObserveOn.subscribe(new AConsumerS104S0100000_17(new ALambdaS901S0100000_17(c0s90, 887), 35), new AConsumerS104S0100000_17(new ALambdaS901S0100000_17(c0s90, 888), 35));
            if (disposableSubscribe != null) {
                ((CompositeDisposable) c0s90.g.getValue(c0s90, kPropertyArr[2])).add(disposableSubscribe);
            }
        }
    }
}
