package com.ss.ugc.aweme;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;
import com.ss.ugc.aweme.EditorBottomConfig;
import com.ss.ugc.aweme.EditorComposer;
import com.ss.ugc.aweme.EditorInstancesShowType;
import com.ss.ugc.aweme.effect.EditorAIGCEffect;
import com.ss.ugc.aweme.effect.EditorEffect;
import com.ss.ugc.aweme.music.Music;
import com.ss.ugc.aweme.sticker.GlobalStickersConfig;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes5.dex */
public class EditorComposer implements Parcelable, Serializable {
    public static final Parcelable.Creator<EditorComposer> CREATOR = new Parcelable.Creator<EditorComposer>() { // from class: X.0GeV
        @Override // android.os.Parcelable.Creator
        public final EditorComposer[] newArray(int i) {
            return new EditorComposer[i];
        }

        @Override // android.os.Parcelable.Creator
        public final EditorComposer createFromParcel(Parcel parcel) {
            EditorInstancesShowType editorInstancesShowTypeValueOf;
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            int i = parcel.readInt();
            ArrayList arrayList = new ArrayList(i);
            for (int i2 = 0; i2 != i; i2++) {
                arrayList.add(parcel.readParcelable(EditorComposer.class.getClassLoader()));
            }
            Music music = (Music) parcel.readParcelable(EditorComposer.class.getClassLoader());
            EditorEffect editorEffect = (EditorEffect) parcel.readParcelable(EditorComposer.class.getClassLoader());
            GlobalStickersConfig globalStickersConfig = (GlobalStickersConfig) parcel.readParcelable(EditorComposer.class.getClassLoader());
            EditorAIGCEffect editorAIGCEffect = (EditorAIGCEffect) parcel.readParcelable(EditorComposer.class.getClassLoader());
            if (parcel.readInt() == 0) {
                editorInstancesShowTypeValueOf = null;
            } else {
                editorInstancesShowTypeValueOf = EditorInstancesShowType.valueOf(parcel.readString());
            }
            return new EditorComposer(arrayList, music, editorEffect, globalStickersConfig, editorAIGCEffect, editorInstancesShowTypeValueOf, (EditorBottomConfig) parcel.readParcelable(EditorComposer.class.getClassLoader()));
        }
    };

    @SerializedName("aigc_effect")
    public EditorAIGCEffect aigcEffect;

    @SerializedName("bottom_config")
    public EditorBottomConfig bottomConfig;

    @SerializedName("effect")
    public EditorEffect effect;

    @SerializedName("global_stickers")
    public GlobalStickersConfig globalStickers;

    @SerializedName("instances")
    public List<EditorInstance> instances;

    @SerializedName("music")
    public Music music;

    @SerializedName("show_type")
    public EditorInstancesShowType showType;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int i) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        List<EditorInstance> list = this.instances;
        dest.writeInt(list.size());
        Iterator<EditorInstance> it = list.iterator();
        while (it.hasNext()) {
            dest.writeParcelable(it.next(), i);
        }
        dest.writeParcelable(this.music, i);
        dest.writeParcelable(this.effect, i);
        dest.writeParcelable(this.globalStickers, i);
        dest.writeParcelable(this.aigcEffect, i);
        EditorInstancesShowType editorInstancesShowType = this.showType;
        if (editorInstancesShowType == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeString(editorInstancesShowType.name());
        }
        dest.writeParcelable(this.bottomConfig, i);
    }

    public final EditorAIGCEffect getAigcEffect() {
        return this.aigcEffect;
    }

    public final EditorBottomConfig getBottomConfig() {
        return this.bottomConfig;
    }

    public final EditorEffect getEffect() {
        return this.effect;
    }

    public final GlobalStickersConfig getGlobalStickers() {
        return this.globalStickers;
    }

    public final List<EditorInstance> getInstances() {
        return this.instances;
    }

    public final Music getMusic() {
        return this.music;
    }

    public final EditorInstancesShowType getShowType() {
        return this.showType;
    }

    public EditorComposer() {
        this(new ArrayList(), null, null, null, null, null, null);
    }

    public final void setAigcEffect(EditorAIGCEffect editorAIGCEffect) {
        this.aigcEffect = editorAIGCEffect;
    }

    public final void setBottomConfig(EditorBottomConfig editorBottomConfig) {
        this.bottomConfig = editorBottomConfig;
    }

    public final void setEffect(EditorEffect editorEffect) {
        this.effect = editorEffect;
    }

    public final void setGlobalStickers(GlobalStickersConfig globalStickersConfig) {
        this.globalStickers = globalStickersConfig;
    }

    public final void setMusic(Music music) {
        this.music = music;
    }

    public final void setShowType(EditorInstancesShowType editorInstancesShowType) {
        this.showType = editorInstancesShowType;
    }

    public final void setInstances(List<EditorInstance> list) {
        Intrinsics.checkNotNullParameter(list, "<set-?>");
        this.instances = list;
    }

    public EditorComposer(List<EditorInstance> instances, Music music, EditorEffect editorEffect, GlobalStickersConfig globalStickersConfig, EditorAIGCEffect editorAIGCEffect, EditorInstancesShowType editorInstancesShowType, EditorBottomConfig editorBottomConfig) {
        Intrinsics.checkNotNullParameter(instances, "instances");
        this.instances = instances;
        this.music = music;
        this.effect = editorEffect;
        this.globalStickers = globalStickersConfig;
        this.aigcEffect = editorAIGCEffect;
        this.showType = editorInstancesShowType;
        this.bottomConfig = editorBottomConfig;
    }
}
