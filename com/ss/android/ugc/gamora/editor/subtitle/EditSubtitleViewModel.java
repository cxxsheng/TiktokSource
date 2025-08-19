package com.ss.android.ugc.gamora.editor.subtitle;

import X.C693740R2z;
import X.InterfaceC711480Rol;
import X.InterfaceC716160RwJ;
import X.InterfaceC738570SrM;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.MutableLiveData;
import com.bytedance.jedi.arch.JediViewModel;
import com.bytedance.jedi.arch.State;
import com.ss.android.ugc.aweme.shortvideo.edit.VideoPublishEditModel;
import com.ss.android.ugc.aweme.shortvideo.subtitle.SubtitleWorker;
import com.ss.android.ugc.aweme.shortvideo.subtitle.UtteranceWithWords;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS373S0000000_17;
import kotlin.jvm.internal.ALambdaS27S0010000_17;
import kotlin.jvm.internal.ALambdaS68S1000000_17;
import kotlin.jvm.internal.ALambdaS901S0100000_17;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes10.dex */
public final class EditSubtitleViewModel extends JediViewModel<EditSubtitleState> implements InterfaceC711480Rol, LifecycleOwner {
    public final InterfaceC716160RwJ a;
    public final VideoPublishEditModel b;
    public final Lifecycle c;
    public final MutableLiveData<Boolean> d;
    public boolean e;
    public boolean f;

    @Override // X.InterfaceC711480Rol
    public final MutableLiveData NW0() {
        return this.d;
    }

    @Override // X.InterfaceC711480Rol
    public final boolean NY() {
        return this.f;
    }

    @Override // androidx.lifecycle.LifecycleOwner
    public final Lifecycle getLifecycle() {
        return this.c;
    }

    @Override // X.InterfaceC711480Rol
    public final boolean isShowing() {
        return this.e;
    }

    @Override // X.InterfaceC711480Rol
    public final void hide() {
        this.e = false;
        setState(AFLambdaS373S0000000_17.get$arr$(301));
    }

    @Override // com.bytedance.jedi.arch.JediViewModel
    public final State defaultState() {
        boolean zBooleanValue;
        boolean zBooleanValue2;
        Boolean enableMandarinTranslation = this.b.getCaptionModel().getEnableMandarinTranslation();
        if (enableMandarinTranslation != null) {
            zBooleanValue = enableMandarinTranslation.booleanValue();
        } else {
            zBooleanValue = false;
        }
        Boolean boolIsMandarinTranslation = this.b.getCaptionModel().isMandarinTranslation();
        if (boolIsMandarinTranslation != null) {
            zBooleanValue2 = boolIsMandarinTranslation.booleanValue();
        } else {
            zBooleanValue2 = false;
        }
        return new EditSubtitleState(new C693740R2z(), null, null, false, false, false, null, CollectionsKt__CollectionsKt.emptyList(), CollectionsKt__CollectionsKt.emptyList(), zBooleanValue, zBooleanValue2, this.b.getCaptionModel().getTranslationLanguage());
    }

    public final void Yk1(boolean z) {
        setState(new ALambdaS27S0010000_17(z, 25));
    }

    public final void Zk1(List<UtteranceWithWords> list) {
        Intrinsics.checkNotNullParameter(list, "list");
        setState(new ALambdaS901S0100000_17(list, (List<String>) 860));
    }

    public final void al1(List<UtteranceWithWords> list) {
        Intrinsics.checkNotNullParameter(list, "list");
        setState(new ALambdaS901S0100000_17(list, (List<String>) 862));
    }

    @Override // X.InterfaceC711480Rol
    public final void LIZ(boolean z) {
        this.e = true;
        this.f = z;
        setState(AFLambdaS373S0000000_17.get$arr$(302));
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v4, types: [com.ss.android.ugc.gamora.editor.subtitle.EditSubtitleViewModel$genSubtitleCallBack$1] */
    public EditSubtitleViewModel(SubtitleWorker worker, VideoPublishEditModel mModel, Lifecycle lifecycle) {
        Intrinsics.checkNotNullParameter(worker, "worker");
        Intrinsics.checkNotNullParameter(mModel, "mModel");
        Intrinsics.checkNotNullParameter(lifecycle, "lifecycle");
        this.a = worker;
        this.b = mModel;
        this.c = lifecycle;
        this.d = new MutableLiveData<>();
        worker.LIZLLL(new InterfaceC738570SrM() { // from class: com.ss.android.ugc.gamora.editor.subtitle.EditSubtitleViewModel$genSubtitleCallBack$1
            @Override // X.InterfaceC738570SrM
            public final void LIZIZ() {
                EditSubtitleViewModel editSubtitleViewModel = this.LIZ;
                editSubtitleViewModel.getClass();
                editSubtitleViewModel.setState(AFLambdaS373S0000000_17.get$arr$(303));
            }

            @Override // X.InterfaceC738570SrM
            public final void LJ() {
                EditSubtitleViewModel editSubtitleViewModel = this.LIZ;
                editSubtitleViewModel.getClass();
                editSubtitleViewModel.setState(new ALambdaS27S0010000_17(false, 27));
            }

            @Override // X.InterfaceC738570SrM
            public final void LJI() {
                EditSubtitleViewModel editSubtitleViewModel = this.LIZ;
                editSubtitleViewModel.getClass();
                editSubtitleViewModel.setState(new ALambdaS27S0010000_17(true, 28));
            }

            @Override // X.InterfaceC738570SrM
            public final void LIZ(boolean z) {
                EditSubtitleViewModel editSubtitleViewModel = this.LIZ;
                editSubtitleViewModel.getClass();
                editSubtitleViewModel.setState(new ALambdaS27S0010000_17(z, 26));
            }

            @Override // X.InterfaceC738570SrM
            public final void LIZJ(List<UtteranceWithWords> list) {
                Intrinsics.checkNotNullParameter(list, "list");
                this.LIZ.Zk1(list);
            }

            @Override // X.InterfaceC738570SrM
            public final void LIZLLL(Function1<? super Boolean, Unit> function1) {
                EditSubtitleViewModel editSubtitleViewModel = this.LIZ;
                editSubtitleViewModel.getClass();
                editSubtitleViewModel.setState(new ALambdaS901S0100000_17(function1, (Function1<? super float[], Unit>) 861));
            }

            @Override // X.InterfaceC738570SrM
            public final void LJFF(boolean z) {
                this.LIZ.setState(new ALambdaS27S0010000_17(z, 24));
            }

            @Override // X.InterfaceC738570SrM
            public final void LJII(String str) {
                this.LIZ.setState(new ALambdaS68S1000000_17(str, 14));
            }

            @Override // X.InterfaceC738570SrM
            public final void LJIIIIZZ(List<UtteranceWithWords> list) {
                Intrinsics.checkNotNullParameter(list, "list");
                this.LIZ.setState(new ALambdaS901S0100000_17(list, (List<String>) 859));
            }
        });
    }
}
