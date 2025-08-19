package com.bytedance.android.livesdkapi.depend.model.live;

import X.InterfaceC21248217yn;
import com.bytedance.android.live.api.IImageModel;
import com.bytedance.tools.kcp.modelx.runtime.FlexModel;
import com.bytedance.tools.kcp.modelx.runtime.internal.json.FlexModelTypeAdapterFactory;
import com.google.gson.annotations.JsonAdapter;

@JsonAdapter(FlexModelTypeAdapterFactory.class)
/* loaded from: classes51.dex */
public interface ILabelInfo extends FlexModel<ILabelInfo> {
    public static final Companion Companion = Companion.LIZ;

    @Override // com.bytedance.tools.kcp.modelx.runtime.FlexModel, com.bytedance.kmp.gamecp.base.message.model.ITeamPlayApplyListChangeMessage
    /* synthetic */ InterfaceC21248217yn castTo(Class cls);

    @Override // com.bytedance.tools.kcp.modelx.runtime.FlexModel, com.bytedance.kmp.gamecp.base.message.model.ITeamPlayApplyListChangeMessage
    /* synthetic */ InterfaceC21248217yn castToOrNull(Class cls);

    long getDisplayType();

    String getExtra();

    long getLabelType();

    IProfilePicSpliceLabel getProfilePicSpliceLabel();

    ISpliceLabel getSpliceLabel();

    IImageModel getWholeLabel();

    void setLabelType(long j);

    /* loaded from: classes16.dex */
    public static final class Companion {
        public static final /* synthetic */ Companion LIZ = new Companion();
        public static final long LIZIZ = 46;
        public static final long LIZJ = 74;
        public static final long LIZLLL = 83;
        public static final long LJ = 84;
        public static final long LJFF = 1;
        public static final long LJI = 2;
        public static final long LJII = 3;
        public static final long LJIIIIZZ = 10009;
        public static final long LJIIIZ = 20001;
        public static final long LJIIJ = 20002;
        public static final long LJIIJJI = 257;
        public static final long LJIIL = 267;

        public static long LIZ() {
            return LJIIIIZZ;
        }

        public final long getTYPE_PAID_LIVE_ASSIST() {
            return LIZIZ;
        }
    }
}
