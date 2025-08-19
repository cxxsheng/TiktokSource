package com.bytedance.android.livesdkapi.depend.model.live.linker;

import X.C918490Zts;
import android.text.TextUtils;
import com.bytedance.android.live.api.IImageModel;
import com.bytedance.android.live.base.model.user.UserIdCompat;
import com.bytedance.android.livesdkapi.depend.model.live.linker.CityEffect;
import com.bytedance.tools.kcp.modelx.runtime.FlexModelBase;
import com.bytedance.tools.kcp.modelx.runtime.internal.decode.FlexModelJsonAdapter;
import com.google.gson.annotations.JsonAdapter;
import com.google.gson.annotations.SerializedName;
import java.util.List;
import java.util.Objects;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function1;

@JsonAdapter(FlexModelJsonAdapter.class)
/* loaded from: classes51.dex */
public class CityEffect extends FlexModelBase<ICityEffect> implements ICityEffect {

    @SerializedName("city")
    public String city;

    @SerializedName("effect_resource")
    public IImageModel cityEffect;

    @SerializedName("show_effect_open_id_list")
    public List<String> showEffectOpenIdList;

    @SerializedName("show_effect_user_id_list")
    public List<Long> showEffectUserIdList;

    @Override // com.bytedance.android.livesdkapi.depend.model.live.linker.ICityEffect
    public String getCity() {
        return this.city;
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.linker.ICityEffect
    public IImageModel getCityEffect() {
        return this.cityEffect;
    }

    public CityEffect() {
        super(ICityEffect.class);
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.linker.ICityEffect
    public List<String> getShowEffectUserIdList() {
        return UserIdCompat.CC.userIds(this.showEffectUserIdList, this.showEffectOpenIdList);
    }

    public int hashCode() {
        int iHashCode;
        int iHashCode2;
        IImageModel iImageModel = this.cityEffect;
        int iHashCode3 = 0;
        if (iImageModel != null) {
            iHashCode = iImageModel.hashCode();
        } else {
            iHashCode = 0;
        }
        int i = iHashCode * 37;
        String str = this.city;
        if (str != null) {
            iHashCode2 = str.hashCode();
        } else {
            iHashCode2 = 0;
        }
        int i2 = (i + iHashCode2) * 37;
        if (getShowEffectUserIdList() != null) {
            iHashCode3 = getShowEffectUserIdList().hashCode();
        }
        return i2 + iHashCode3;
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.linker.ICityEffect
    public void setCity(String str) {
        this.city = str;
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.linker.ICityEffect
    public void setCityEffect(IImageModel iImageModel) {
        this.cityEffect = iImageModel;
    }

    public static /* synthetic */ Long lambda$setShowEffectUserIdList$0(String str) {
        return Long.valueOf(C918490Zts.LJFF(str));
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.linker.ICityEffect
    public void setShowEffectUserIdList(List<String> list) {
        if (list == null) {
            this.showEffectUserIdList = null;
        } else {
            this.showEffectUserIdList = CollectionsKt___CollectionsKt.map(list, new Function1() { // from class: X.0ANr
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return CityEffect.lambda$setShowEffectUserIdList$0((String) obj);
                }
            });
        }
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        CityEffect cityEffect = (CityEffect) obj;
        IImageModel iImageModel = this.cityEffect;
        if (iImageModel != null ? iImageModel.equals(cityEffect.cityEffect) : cityEffect.cityEffect == null) {
            if (TextUtils.equals(this.city, cityEffect.city) && ((getShowEffectUserIdList() == null && cityEffect.getShowEffectUserIdList() == null) || Objects.equals(getShowEffectUserIdList(), cityEffect.getShowEffectUserIdList()))) {
                return true;
            }
        }
        return false;
    }
}
