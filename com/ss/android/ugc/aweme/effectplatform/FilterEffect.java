package com.ss.android.ugc.aweme.effectplatform;

import X.C1394670mHu;
import android.os.Parcel;
import android.os.Parcelable;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.effectplatform.FilterEffect;
import com.ss.android.ugc.effectmanager.common.model.UrlModel;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes24.dex */
public final class FilterEffect extends Effect {

    @SerializedName("is_buildin")
    public boolean buildIn;

    @SerializedName("is_checked")
    public boolean checked;
    public final Effect kEffect;
    public static final C1394670mHu Companion = new Object() { // from class: X.0mHu
    };
    public static final Parcelable.Creator<FilterEffect> CREATOR = new Parcelable.Creator<FilterEffect>() { // from class: X.0mHt
        @Override // android.os.Parcelable.Creator
        public final FilterEffect[] newArray(int i) {
            return new FilterEffect[i];
        }

        @Override // android.os.Parcelable.Creator
        public final FilterEffect createFromParcel(Parcel source) throws IllegalAccessException, IllegalArgumentException {
            boolean z;
            Object objCreateFromParcel;
            Parcelable.Creator creator;
            Intrinsics.checkNotNullParameter(source, "source");
            Effect effect = null;
            try {
                Object obj = Effect.class.getField("CREATOR").get(null);
                if ((obj instanceof Parcelable.Creator) && (creator = (Parcelable.Creator) obj) != null) {
                    objCreateFromParcel = creator.createFromParcel(source);
                } else {
                    objCreateFromParcel = null;
                }
                if (objCreateFromParcel instanceof Effect) {
                    effect = (Effect) objCreateFromParcel;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.eff1.FilterEffect$Companion$CREATOR$1", "cfpar3", "java/lang/Exception", ProfileManager.VERSION);
            }
            if (effect == null) {
                effect = new Effect("", new ArrayList(), null, "", "", "", new UrlModel(new ArrayList(), null, null, null), new UrlModel(new ArrayList(), null, null, null), new UrlModel(new ArrayList(), null, null, null), new UrlModel(new ArrayList(), null, null, null), 0, new ArrayList(), null, new ArrayList(), "", null, new ArrayList(), null, 0, 0, "", "", "", "", null, null, "", "", "", false, "", false, "", null, 0L, "", null, 0L, null, null, null, "", "", false, "", "", null, "0.0.10.15", null, null, null, null, null, null, null, null, -1, -1L, null, -1L, new UrlModel(new ArrayList(), null, null, null), null, 0L, null, null, 0L, 0, 0L, false, "", null);
            }
            FilterEffect filterEffect = new FilterEffect(effect);
            boolean z2 = true;
            if (source.readByte() != 0) {
                z = true;
            } else {
                z = false;
            }
            filterEffect.setChecked(z);
            if (source.readByte() == 0) {
                z2 = false;
            }
            filterEffect.setBuildIn(z2);
            return filterEffect;
        }
    };

    @Override // com.ss.android.ugc.effectmanager.effect.model.Effect, android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public final int getInt(boolean z) {
        return z ? 1 : 0;
    }

    public final int toInt(boolean z) {
        return z ? 1 : 0;
    }

    public final boolean getBuildIn() {
        return this.buildIn;
    }

    public final boolean getChecked() {
        return this.checked;
    }

    public final Effect getKEffect() {
        return this.kEffect;
    }

    public final void setBuildIn(boolean z) {
        this.buildIn = z;
    }

    public final void setChecked(boolean z) {
        this.checked = z;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FilterEffect(Effect kEffect) {
        super(kEffect);
        Intrinsics.checkNotNullParameter(kEffect, "kEffect");
        this.kEffect = kEffect;
    }

    @Override // com.ss.android.ugc.effectmanager.effect.model.Effect, android.os.Parcelable
    public void writeToParcel(Parcel dest, int i) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        Effect effect = this.kEffect;
        if (effect != null) {
            effect.writeToParcel(dest, i);
        } else {
            super.writeToParcel(dest, i);
        }
        dest.writeByte((byte) getInt(this.checked));
        dest.writeByte((byte) getInt(this.checked));
    }
}
