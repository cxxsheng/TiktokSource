package com.ss.android.ugc.aweme.music.model;

import X.C1335850kl2;
import com.bytedance.lighten.core.listener.ImageDisplayListener;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes23.dex */
public final class MusicMaterialCardData {
    public String buttonText;
    public boolean hasShow;
    public ImageDisplayListener imageDisplayListener;
    public Function1<? super Boolean, Unit> onItemClick;
    public Function1<? super Integer, Unit> onItemShow;
    public String subTitle;
    public String title;
    public Integer type;
    public UrlModel urlModel;

    public MusicMaterialCardData() {
        throw null;
    }

    public final void LJIIIZ() {
        this.hasShow = true;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof MusicMaterialCardData)) {
            return false;
        }
        MusicMaterialCardData musicMaterialCardData = (MusicMaterialCardData) obj;
        return Intrinsics.areEqual(this.urlModel, musicMaterialCardData.urlModel) && Intrinsics.areEqual(this.title, musicMaterialCardData.title) && Intrinsics.areEqual(this.subTitle, musicMaterialCardData.subTitle) && Intrinsics.areEqual(this.buttonText, musicMaterialCardData.buttonText) && Intrinsics.areEqual(this.onItemClick, musicMaterialCardData.onItemClick) && Intrinsics.areEqual(this.imageDisplayListener, musicMaterialCardData.imageDisplayListener) && Intrinsics.areEqual(this.type, musicMaterialCardData.type) && Intrinsics.areEqual(this.onItemShow, musicMaterialCardData.onItemShow) && this.hasShow == musicMaterialCardData.hasShow;
    }

    public final int hashCode() {
        UrlModel urlModel = this.urlModel;
        int iHashCode = (urlModel == null ? 0 : urlModel.hashCode()) * 31;
        String str = this.title;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.subTitle;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.buttonText;
        int iHashCode4 = (((iHashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31) + this.onItemClick.hashCode()) * 31;
        ImageDisplayListener imageDisplayListener = this.imageDisplayListener;
        int iHashCode5 = (iHashCode4 + (imageDisplayListener == null ? 0 : imageDisplayListener.hashCode())) * 31;
        Integer num = this.type;
        return ((((iHashCode5 + (num != null ? num.hashCode() : 0)) * 31) + this.onItemShow.hashCode()) * 31) + (this.hasShow ? 1231 : 1237);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("MusicMaterialCardData(urlModel=");
        sb.append(this.urlModel);
        sb.append(", title=");
        sb.append(this.title);
        sb.append(", subTitle=");
        sb.append(this.subTitle);
        sb.append(", buttonText=");
        sb.append(this.buttonText);
        sb.append(", onItemClick=");
        sb.append(this.onItemClick);
        sb.append(", imageDisplayListener=");
        sb.append(this.imageDisplayListener);
        sb.append(", type=");
        sb.append(this.type);
        sb.append(", onItemShow=");
        sb.append(this.onItemShow);
        sb.append(", hasShow=");
        sb.append(this.hasShow);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String LIZ() {
        return this.buttonText;
    }

    public final boolean LIZIZ() {
        return this.hasShow;
    }

    public final ImageDisplayListener LIZJ() {
        return this.imageDisplayListener;
    }

    public final Function1<Boolean, Unit> LIZLLL() {
        return this.onItemClick;
    }

    public final Function1<Integer, Unit> LJ() {
        return this.onItemShow;
    }

    public final String LJFF() {
        return this.subTitle;
    }

    public final String LJI() {
        return this.title;
    }

    public final Integer LJII() {
        return this.type;
    }

    public final UrlModel LJIIIIZZ() {
        return this.urlModel;
    }

    public MusicMaterialCardData(UrlModel urlModel, String str, String str2, String str3, Function1 onItemClick, C1335850kl2 c1335850kl2, Integer num, Function1 onItemShow) {
        Intrinsics.checkNotNullParameter(onItemClick, "onItemClick");
        Intrinsics.checkNotNullParameter(onItemShow, "onItemShow");
        this.urlModel = urlModel;
        this.title = str;
        this.subTitle = str2;
        this.buttonText = str3;
        this.onItemClick = onItemClick;
        this.imageDisplayListener = c1335850kl2;
        this.type = num;
        this.onItemShow = onItemShow;
        this.hasShow = false;
    }
}
