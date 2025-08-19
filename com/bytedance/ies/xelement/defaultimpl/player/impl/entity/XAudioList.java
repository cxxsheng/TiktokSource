package com.bytedance.ies.xelement.defaultimpl.player.impl.entity;

import X.InterfaceC2349761Grj;
import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes33.dex */
public final class XAudioList {

    @SerializedName("list")
    public List<XAudioSrc> mDataSet;

    @SerializedName("id")
    public String mId = "";

    @SerializedName("position")
    public Integer mPosition = 0;

    public final InterfaceC2349761Grj toPlaylist() {
        final int iIntValue;
        final String str = this.mId;
        if (str == null) {
            str = "";
        }
        final List<XAudioSrc> listEmptyList = this.mDataSet;
        if (listEmptyList == null) {
            listEmptyList = CollectionsKt__CollectionsKt.emptyList();
        }
        Integer num = this.mPosition;
        if (num != null) {
            iIntValue = num.intValue();
        } else {
            iIntValue = 0;
        }
        return new InterfaceC2349761Grj(str, listEmptyList, iIntValue) { // from class: X.101Y
            public final String LIZ;
            public final List<InterfaceC2200501AxZ> LIZIZ;
            public int LIZJ;

            @Override // X.InterfaceC2349761Grj
            public final List<InterfaceC2200501AxZ> LIZIZ() {
                return this.LIZIZ;
            }

            @Override // X.InterfaceC2349761Grj
            public final int getCurrentIndex() {
                return this.LIZJ;
            }

            @Override // X.InterfaceC2349761Grj
            public final String getId() {
                return this.LIZ;
            }

            @Override // X.InterfaceC2349761Grj
            public final void LIZ(int i) {
                this.LIZJ = i;
            }

            /* JADX WARN: Multi-variable type inference failed */
            {
                Intrinsics.checkNotNullParameter(str, "id");
                Intrinsics.checkNotNullParameter(listEmptyList, "dataSet");
                this.LIZ = str;
                this.LIZIZ = listEmptyList;
                this.LIZJ = iIntValue;
            }
        };
    }
}
