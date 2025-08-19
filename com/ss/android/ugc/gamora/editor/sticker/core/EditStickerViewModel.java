package com.ss.android.ugc.gamora.editor.sticker.core;

import X.C693740R2z;
import X.InterfaceC383470Ety;
import androidx.lifecycle.MutableLiveData;
import com.bytedance.jedi.arch.JediViewModel;
import com.bytedance.jedi.arch.State;
import kotlin.Deprecated;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.ReplaceWith;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS300S0000000_4;

@Deprecated(message = "use EditStickerViewModelV2 instead", replaceWith = @ReplaceWith(expression = "EditStickerViewModelV2", imports = {}))
/* loaded from: classes10.dex */
public final class EditStickerViewModel extends JediViewModel<EditStickerState> implements InterfaceC383470Ety {
    public final Lazy a = LazyKt__LazyJVMKt.lazy(AFLambdaS300S0000000_4.get$arr$(1013));
    public final Lazy b = LazyKt__LazyJVMKt.lazy(AFLambdaS300S0000000_4.get$arr$(1012));
    public final Lazy c = LazyKt__LazyJVMKt.lazy((EditStickerViewModel$inTimeEditView$2) new Function0<MutableLiveData<Boolean>>() { // from class: com.ss.android.ugc.gamora.editor.sticker.core.EditStickerViewModel$inTimeEditView$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ MutableLiveData<Boolean> invoke() {
            MutableLiveData<Boolean> mutableLiveData = new MutableLiveData<>();
            mutableLiveData.setValue(Boolean.FALSE);
            return mutableLiveData;
        }
    });
    public final Lazy d = LazyKt__LazyJVMKt.lazy((EditStickerViewModel$inPinEditView$2) new Function0<MutableLiveData<Boolean>>() { // from class: com.ss.android.ugc.gamora.editor.sticker.core.EditStickerViewModel$inPinEditView$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ MutableLiveData<Boolean> invoke() {
            MutableLiveData<Boolean> mutableLiveData = new MutableLiveData<>();
            mutableLiveData.setValue(Boolean.FALSE);
            return mutableLiveData;
        }
    });
    public final Lazy e = LazyKt__LazyJVMKt.lazy((EditStickerViewModel$inSubtitleScene$2) new Function0<MutableLiveData<Boolean>>() { // from class: com.ss.android.ugc.gamora.editor.sticker.core.EditStickerViewModel$inSubtitleScene$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ MutableLiveData<Boolean> invoke() {
            MutableLiveData<Boolean> mutableLiveData = new MutableLiveData<>();
            mutableLiveData.setValue(Boolean.FALSE);
            return mutableLiveData;
        }
    });
    public final Lazy f = LazyKt__LazyJVMKt.lazy((EditStickerViewModel$initMentionShowed$2) new Function0<MutableLiveData<Boolean>>() { // from class: com.ss.android.ugc.gamora.editor.sticker.core.EditStickerViewModel$initMentionShowed$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ MutableLiveData<Boolean> invoke() {
            MutableLiveData<Boolean> mutableLiveData = new MutableLiveData<>();
            mutableLiveData.setValue(Boolean.FALSE);
            return mutableLiveData;
        }
    });
    public final Lazy g = LazyKt__LazyJVMKt.lazy(AFLambdaS300S0000000_4.get$arr$(1011));

    @Override // com.bytedance.jedi.arch.JediViewModel
    public final State defaultState() {
        return new EditStickerState(new C693740R2z(), null);
    }
}
