package com.bytedance.android.livesdkapi.depend.model.live.linker;

import com.bytedance.android.live.api.IImageModel;
import com.bytedance.tools.kcp.modelx.runtime.FlexModelBase;
import com.bytedance.tools.kcp.modelx.runtime.internal.decode.FlexModelJsonAdapter;
import com.google.gson.annotations.JsonAdapter;
import com.google.gson.annotations.SerializedName;

@JsonAdapter(FlexModelJsonAdapter.class)
/* loaded from: classes51.dex */
public class MatchEffect extends FlexModelBase<IMatchEffect> implements IMatchEffect {

    @SerializedName("effect_resource")
    public IImageModel matchEffect;

    @SerializedName("show_effect")
    public boolean showEffect;

    @Override // com.bytedance.android.livesdkapi.depend.model.live.linker.IMatchEffect
    public IImageModel getMatchEffect() {
        return this.matchEffect;
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.linker.IMatchEffect
    public boolean getShowEffect() {
        return this.showEffect;
    }

    public MatchEffect() {
        super(IMatchEffect.class);
    }

    public int hashCode() {
        int iHashCode;
        int i = (this.showEffect ? 1 : 0) * 37;
        IImageModel iImageModel = this.matchEffect;
        if (iImageModel != null) {
            iHashCode = iImageModel.hashCode();
        } else {
            iHashCode = 0;
        }
        return i + iHashCode;
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.linker.IMatchEffect
    public void setMatchEffect(IImageModel iImageModel) {
        this.matchEffect = iImageModel;
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.linker.IMatchEffect
    public void setShowEffect(boolean z) {
        this.showEffect = z;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        MatchEffect matchEffect = (MatchEffect) obj;
        if (this.showEffect == matchEffect.showEffect) {
            IImageModel iImageModel = this.matchEffect;
            if (iImageModel == null) {
                if (matchEffect.matchEffect == null) {
                    return true;
                }
            } else if (iImageModel.equals(matchEffect.matchEffect)) {
                return true;
            }
        }
        return false;
    }
}
