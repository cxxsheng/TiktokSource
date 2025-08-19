package com.ss.android.ugc.aweme.lvideo.theater.model;

import X.C09KK;
import X.C0Y56;
import X.C10CD;
import X.InterfaceC1684060tof;
import X.InterfaceC2383809Fp;
import android.graphics.drawable.Drawable;
import com.bytedance.lighten.core.BlurOptions;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.LogPbBean;
import com.ss.android.ugc.aweme.feed.model.Video;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.o.oplayer.config.RenderType;
import com.ss.ugc.aweme.AlbumInfoStruct;
import com.ss.ugc.aweme.FakeHorizontalStruct;
import com.ss.ugc.aweme.LVideoBriefStruct;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes45.dex */
public final class PreviewLVideo implements InterfaceC2383809Fp, QModel, C0Y56, C10CD {
    public final boolean isCollect;
    public final LogPbBean logPbBean;
    public final C09KK previewInfo;

    public final PreviewLVideo copy(C09KK previewInfo, LogPbBean logPbBean, boolean z) {
        Intrinsics.checkNotNullParameter(previewInfo, "previewInfo");
        return new PreviewLVideo(previewInfo, logPbBean, z);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof PreviewLVideo)) {
            return false;
        }
        PreviewLVideo previewLVideo = (PreviewLVideo) obj;
        return Intrinsics.areEqual(this.previewInfo, previewLVideo.previewInfo) && Intrinsics.areEqual(this.logPbBean, previewLVideo.logPbBean) && this.isCollect == previewLVideo.isCollect;
    }

    public int hashCode() {
        int iHashCode = this.previewInfo.hashCode() * 31;
        LogPbBean logPbBean = this.logPbBean;
        return ((iHashCode + (logPbBean == null ? 0 : logPbBean.hashCode())) * 31) + (this.isCollect ? 1231 : 1237);
    }

    @Override // com.ss.android.ugc.aweme.kiwi.model.QModel
    public int modelType() {
        return 1008611;
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PreviewLVideo(previewInfo=");
        sb.append(this.previewInfo);
        sb.append(", logPbBean=");
        sb.append(this.logPbBean);
        sb.append(", isCollect=");
        sb.append(this.isCollect);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public LogPbBean getLogPbBean() {
        return this.logPbBean;
    }

    @Override // X.C10CD
    public C09KK getPreviewInfo() {
        return this.previewInfo;
    }

    public boolean isCollect() {
        return this.isCollect;
    }

    @Override // X.C0Y56
    public InterfaceC1684060tof getPlayModel() {
        return new InterfaceC1684060tof() { // from class: X.09KJ
            @Override // X.InterfaceC1684060tof
            public final C1683440tnf LIZ() {
                return null;
            }

            @Override // X.InterfaceC1684060tof
            public final RenderType LIZIZ() {
                return null;
            }

            @Override // X.InterfaceC1684060tof
            public final Drawable LIZLLL() {
                return null;
            }

            @Override // X.InterfaceC1684060tof
            public final Drawable LJ() {
                return null;
            }

            @Override // X.InterfaceC1684060tof
            public final FakeHorizontalStruct LJFF() {
                return null;
            }

            @Override // X.InterfaceC1684060tof
            public final BlurOptions LJI() {
                return null;
            }

            @Override // X.InterfaceC1684060tof
            public final Pair<Float, Float> getContainerSize() {
                return null;
            }

            @Override // X.InterfaceC1684060tof
            public final String id() {
                return null;
            }

            @Override // X.InterfaceC1684060tof
            public final UrlModel LJII() {
                LVideoBriefStruct lVideoBriefStruct;
                AlbumInfoStruct albumInfoStruct;
                UrlModel urlModel;
                Aweme awemeLIZ = this.LIZ.getPreviewInfo().LIZ();
                if (awemeLIZ == null || (lVideoBriefStruct = awemeLIZ.lvideoBrief) == null || (albumInfoStruct = lVideoBriefStruct.albumInfo) == null || (urlModel = albumInfoStruct.cover) == null) {
                    return new UrlModel();
                }
                return urlModel;
            }

            @Override // X.InterfaceC1684060tof
            public final Float LIZJ() {
                Integer numValueOf;
                float fIntValue;
                Video video;
                Video video2;
                Aweme awemeLIZ = this.LIZ.getPreviewInfo().LIZ();
                Integer numValueOf2 = null;
                if (awemeLIZ != null && (video2 = awemeLIZ.getVideo()) != null) {
                    numValueOf = Integer.valueOf(video2.getWidth());
                } else {
                    numValueOf = null;
                }
                Aweme awemeLIZ2 = this.LIZ.getPreviewInfo().LIZ();
                if (awemeLIZ2 != null && (video = awemeLIZ2.getVideo()) != null) {
                    numValueOf2 = Integer.valueOf(video.getHeight());
                }
                if (numValueOf != null && numValueOf2 != null) {
                    fIntValue = numValueOf.intValue() / numValueOf2.intValue();
                } else {
                    fIntValue = 1.7777778f;
                }
                return Float.valueOf(fIntValue);
            }
        };
    }

    public PreviewLVideo(C09KK previewInfo, LogPbBean logPbBean, boolean z) {
        Intrinsics.checkNotNullParameter(previewInfo, "previewInfo");
        this.previewInfo = previewInfo;
        this.logPbBean = logPbBean;
        this.isCollect = z;
    }
}
