package com.ss.android.ugc.aweme.tools.cutsamemv.data;

import X.C423270Gby;
import android.os.Parcel;
import android.os.Parcelable;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.tools.cutsamemv.data.MvEffect;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import java.io.Serializable;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes2.dex */
public final class MvEffect extends Effect {
    public static final C423270Gby CREATOR = new Parcelable.Creator<MvEffect>() { // from class: X.0Gby
        @Override // android.os.Parcelable.Creator
        public final MvEffect[] newArray(int i) {
            return new MvEffect[i];
        }

        @Override // android.os.Parcelable.Creator
        public final MvEffect createFromParcel(Parcel parcel) throws IllegalAccessException, IllegalArgumentException {
            Effect effect;
            UrlModel urlModel;
            Object objCreateFromParcel;
            Parcelable.Creator creator;
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            User user = null;
            try {
                Object obj = Effect.class.getField("CREATOR").get(null);
                if ((obj instanceof Parcelable.Creator) && (creator = (Parcelable.Creator) obj) != null) {
                    objCreateFromParcel = creator.createFromParcel(parcel);
                } else {
                    objCreateFromParcel = null;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.t.cut.dat.mve", "cfpar3", "java/lang/Exception", ProfileManager.VERSION);
            }
            if (objCreateFromParcel instanceof Effect) {
                effect = (Effect) objCreateFromParcel;
            } else {
                effect = null;
            }
            if (effect == null) {
                effect = new Effect("", new ArrayList(), null, "", "", "", new com.ss.android.ugc.effectmanager.common.model.UrlModel(new ArrayList(), null, null, null), new com.ss.android.ugc.effectmanager.common.model.UrlModel(new ArrayList(), null, null, null), new com.ss.android.ugc.effectmanager.common.model.UrlModel(new ArrayList(), null, null, null), new com.ss.android.ugc.effectmanager.common.model.UrlModel(new ArrayList(), null, null, null), 0, new ArrayList(), null, new ArrayList(), "", null, new ArrayList(), null, 0, 0, "", "", "", "", null, null, "", "", "", false, "", false, "", null, 0L, "", null, 0L, null, null, null, "", "", false, "", "", null, "0.0.10.15", null, null, null, null, null, null, null, null, -1, -1L, null, -1L, new com.ss.android.ugc.effectmanager.common.model.UrlModel(new ArrayList(), null, null, null), null, 0L, null, null, 0L, 0, 0L, false, "", null);
            }
            MvEffect mvEffect = new MvEffect(effect);
            mvEffect.setUsageAmount(parcel.readLong());
            Serializable serializable = parcel.readSerializable();
            if (serializable instanceof UrlModel) {
                urlModel = (UrlModel) serializable;
            } else {
                urlModel = null;
            }
            mvEffect.setDynamicCover(urlModel);
            Serializable serializable2 = parcel.readSerializable();
            if (serializable2 instanceof User) {
                user = (User) serializable2;
            }
            mvEffect.setAuthor(user);
            return mvEffect;
        }
    };

    @SerializedName("author")
    public User author;

    @SerializedName("dynamic_cover")
    public UrlModel dynamicCover;
    public final Effect kEffect;

    @SerializedName("usage_amount")
    public long usageAmount;

    @Override // com.ss.android.ugc.effectmanager.effect.model.Effect, android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public final User getAuthor() {
        return this.author;
    }

    public final UrlModel getDynamicCover() {
        return this.dynamicCover;
    }

    public final Effect getKEffect() {
        return this.kEffect;
    }

    public final long getUsageAmount() {
        return this.usageAmount;
    }

    public final void setAuthor(User user) {
        this.author = user;
    }

    public final void setDynamicCover(UrlModel urlModel) {
        this.dynamicCover = urlModel;
    }

    public final void setUsageAmount(long j) {
        this.usageAmount = j;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MvEffect(Effect kEffect) {
        super("", new ArrayList(), null, "", "", "", new com.ss.android.ugc.effectmanager.common.model.UrlModel(new ArrayList(), null, null, null), new com.ss.android.ugc.effectmanager.common.model.UrlModel(new ArrayList(), null, null, null), new com.ss.android.ugc.effectmanager.common.model.UrlModel(new ArrayList(), null, null, null), new com.ss.android.ugc.effectmanager.common.model.UrlModel(new ArrayList(), null, null, null), 0, new ArrayList(), null, new ArrayList(), "", null, new ArrayList(), null, 0, 0, "", "", "", "", null, null, "", "", "", false, "", false, "", null, 0L, "", null, 0L, null, null, null, "", "", false, "", "", null, "0.0.10.15", null, null, null, null, null, null, null, null, -1, -1L, null, -1L, new com.ss.android.ugc.effectmanager.common.model.UrlModel(new ArrayList(), null, null, null), null, 0L, null, null, 0L, 0, 0L, false, "", null);
        Intrinsics.checkNotNullParameter(kEffect, "kEffect");
        this.kEffect = kEffect;
        this.usageAmount = -1L;
    }

    @Override // com.ss.android.ugc.effectmanager.effect.model.Effect, android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        Intrinsics.checkNotNullParameter(parcel, "parcel");
        Effect effect = this.kEffect;
        if (effect != null) {
            effect.writeToParcel(parcel, i);
        } else {
            super.writeToParcel(parcel, i);
        }
        parcel.writeLong(this.usageAmount);
        parcel.writeSerializable(this.dynamicCover);
        parcel.writeSerializable(this.author);
    }
}
