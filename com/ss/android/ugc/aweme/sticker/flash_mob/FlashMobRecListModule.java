package com.ss.android.ugc.aweme.sticker.flash_mob;

import X.C1AAI;
import X.C2306081F8h;
import X.C2306101F8j;
import X.InterfaceC2306071F8g;
import Y.AConsumerS137S0100000_50;
import android.text.Editable;
import android.text.TextWatcher;
import androidx.appcompat.widget.AppCompatEditText;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.sticker.flash_mob.FlashMobRecListModule;
import io.reactivex.BackpressureStrategy;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import io.reactivex.subjects.PublishSubject;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.TimeUnit;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__MutableCollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS315S0000000_17;
import kotlin.jvm.internal.ALambdaS934S0100000_50;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes47.dex */
public final class FlashMobRecListModule {
    public final AppCompatEditText LIZ;
    public final FlashMobRecScene LIZIZ;
    public final InterfaceC2306071F8g LIZJ;
    public final boolean LIZLLL;
    public final CompositeDisposable LJ;
    public final PublishSubject<String> LJFF;
    public final Lazy LJI;
    public boolean LJII;
    public boolean LJIIIIZZ;
    public final C2306081F8h LJIIIZ;

    public final void LIZIZ() {
        this.LJIIIIZZ = true;
        if (this.LJII) {
            return;
        }
        this.LIZ.addTextChangedListener(this.LJIIIZ);
        if (this.LJ.size() <= 0) {
            Disposable disposableLJJIJ = this.LJFF.toFlowable(BackpressureStrategy.LATEST).LJII(150L, TimeUnit.MILLISECONDS).LJJIJ(new AConsumerS137S0100000_50((Function1) new ALambdaS934S0100000_50(this, 233), 48));
            Intrinsics.checkNotNullExpressionValue(disposableLJJIJ, "subscribe(...)");
            this.LJ.add(disposableLJJIJ);
        }
        this.LJII = true;
    }

    public final void LIZ(Function0<Unit> block) {
        Intrinsics.checkNotNullParameter(block, "block");
        this.LIZ.removeTextChangedListener(this.LJIIIZ);
        block.invoke();
        this.LIZ.addTextChangedListener(this.LJIIIZ);
    }

    public final void LIZJ(List<C2306101F8j> list) {
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            ((C2306101F8j) it.next()).LIZJ = true;
        }
        FlashMobRecScene flashMobRecScene = this.LIZIZ;
        int i = C1AAI.LIZ[flashMobRecScene.ordinal()];
        if (i != 1) {
            if (i != 2) {
                if (i == 3) {
                    flashMobRecScene.defaultNull();
                    return;
                }
                throw new NoWhenBranchMatchedException();
            }
            flashMobRecScene.defaultNull();
            return;
        }
        if (!(!list.isEmpty())) {
            return;
        }
        CollectionsKt__MutableCollectionsKt.removeFirstOrNull(list);
    }

    /* JADX WARN: Type inference failed for: r0v9, types: [X.1F8h] */
    public FlashMobRecListModule(AppCompatEditText widget, FlashMobRecScene scene, InterfaceC2306071F8g callback) {
        Intrinsics.checkNotNullParameter(widget, "widget");
        Intrinsics.checkNotNullParameter(scene, "scene");
        Intrinsics.checkNotNullParameter(callback, "callback");
        this.LIZ = widget;
        this.LIZIZ = scene;
        this.LIZJ = callback;
        this.LIZLLL = true;
        this.LJ = new CompositeDisposable();
        PublishSubject<String> publishSubjectCreate = PublishSubject.create();
        Intrinsics.checkNotNullExpressionValue(publishSubjectCreate, "create(...)");
        this.LJFF = publishSubjectCreate;
        this.LJI = LazyKt__LazyJVMKt.lazy(AFLambdaS315S0000000_17.get$arr$(164));
        this.LJIIIIZZ = true;
        this.LJIIIZ = new TextWatcher() { // from class: X.1F8h
            @Override // android.text.TextWatcher
            public final void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
            }

            @Override // android.text.TextWatcher
            public final void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
            }

            @Override // android.text.TextWatcher
            public final void afterTextChanged(Editable s) {
                Intrinsics.checkNotNullParameter(s, "s");
                if (s.length() == 0) {
                    this.a.LIZJ.LIZLLL();
                    return;
                }
                if (StringsKt__StringsKt.endsWith$default((CharSequence) s.toString(), '@', false, 2, (Object) null) || StringsKt__StringsKt.endsWith$default((CharSequence) s.toString(), '#', false, 2, (Object) null) || s.length() > 20) {
                    return;
                }
                FlashMobRecListModule flashMobRecListModule = this.a;
                if (!flashMobRecListModule.LJIIIIZZ) {
                    return;
                }
                flashMobRecListModule.LJFF.onNext(s.toString());
                C743850Szs c743850Szs = C743850Szs.LIZJ;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("text: ");
                sb.append((Object) s);
                c743850Szs.LJIILIIL("FlashMobRec", "afterTextChange", StringBuilderCache.release(sb));
            }
        };
    }
}
