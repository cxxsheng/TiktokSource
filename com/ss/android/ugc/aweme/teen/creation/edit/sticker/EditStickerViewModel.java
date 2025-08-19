package com.ss.android.ugc.aweme.teen.creation.edit.sticker;

import X.C693740R2z;
import X.InterfaceC722130SEe;
import androidx.lifecycle.MutableLiveData;
import com.bytedance.jedi.arch.JediViewModel;
import com.bytedance.jedi.arch.State;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS300S0000000_4;
import kotlin.jvm.internal.AFLambdaS373S0000000_17;

/* loaded from: classes10.dex */
public final class EditStickerViewModel extends JediViewModel<EditStickerState> implements InterfaceC722130SEe {
    public final Lazy a = LazyKt__LazyJVMKt.lazy(AFLambdaS300S0000000_4.get$arr$(954));
    public final Lazy b = LazyKt__LazyJVMKt.lazy(AFLambdaS300S0000000_4.get$arr$(953));
    public final Lazy c;
    public final Lazy d;
    public final Lazy e;
    public final Lazy f;

    public final MutableLiveData<Boolean> Yk1() {
        return (MutableLiveData) this.c.getValue();
    }

    @Override // X.InterfaceC722130SEe
    public final void hj1() {
        setStateImmediate(AFLambdaS373S0000000_17.get$arr$(97));
    }

    @Override // com.bytedance.jedi.arch.JediViewModel
    public final State defaultState() {
        return new EditStickerState(new C693740R2z(), null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null);
    }

    public EditStickerViewModel() {
        new MutableLiveData();
        this.c = LazyKt__LazyJVMKt.lazy((EditStickerViewModel$inTimeEditView$2) new Function0<MutableLiveData<Boolean>>() { // from class: com.ss.android.ugc.aweme.teen.creation.edit.sticker.EditStickerViewModel$inTimeEditView$2
            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ MutableLiveData<Boolean> invoke() {
                MutableLiveData<Boolean> mutableLiveData = new MutableLiveData<>();
                mutableLiveData.setValue(Boolean.FALSE);
                return mutableLiveData;
            }
        });
        this.d = LazyKt__LazyJVMKt.lazy((EditStickerViewModel$inPinEditView$2) new Function0<MutableLiveData<Boolean>>() { // from class: com.ss.android.ugc.aweme.teen.creation.edit.sticker.EditStickerViewModel$inPinEditView$2
            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ MutableLiveData<Boolean> invoke() {
                MutableLiveData<Boolean> mutableLiveData = new MutableLiveData<>();
                mutableLiveData.setValue(Boolean.FALSE);
                return mutableLiveData;
            }
        });
        this.e = LazyKt__LazyJVMKt.lazy((EditStickerViewModel$initMentionShowed$2) new Function0<MutableLiveData<Boolean>>() { // from class: com.ss.android.ugc.aweme.teen.creation.edit.sticker.EditStickerViewModel$initMentionShowed$2
            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ MutableLiveData<Boolean> invoke() {
                MutableLiveData<Boolean> mutableLiveData = new MutableLiveData<>();
                mutableLiveData.setValue(Boolean.FALSE);
                return mutableLiveData;
            }
        });
        this.f = LazyKt__LazyJVMKt.lazy(AFLambdaS300S0000000_4.get$arr$(952));
        new MutableLiveData();
    }
}
