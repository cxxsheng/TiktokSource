package com.bytedance.android.livesdkapi.depend.model.live;

import X.InterfaceC21248217yn;
import com.bytedance.tools.kcp.modelx.runtime.FlexModel;
import com.bytedance.tools.kcp.modelx.runtime.internal.decode.FlexModelJsonAdapter;
import com.google.gson.annotations.JsonAdapter;
import java.util.List;

@JsonAdapter(FlexModelJsonAdapter.class)
/* loaded from: classes51.dex */
public interface ILiveCoreSDKData extends FlexModel<ILiveCoreSDKData> {

    @JsonAdapter(FlexModelJsonAdapter.class)
    /* loaded from: classes16.dex */
    public interface ICameraHorizontalPosition extends FlexModel<ICameraHorizontalPosition> {
        @Override // com.bytedance.tools.kcp.modelx.runtime.FlexModel, com.bytedance.kmp.gamecp.base.message.model.ITeamPlayApplyListChangeMessage
        /* synthetic */ InterfaceC21248217yn castTo(Class cls);

        @Override // com.bytedance.tools.kcp.modelx.runtime.FlexModel, com.bytedance.kmp.gamecp.base.message.model.ITeamPlayApplyListChangeMessage
        /* synthetic */ InterfaceC21248217yn castToOrNull(Class cls);

        int getAnchor();

        float getH();

        float getW();

        float getX();

        float getY();
    }

    @JsonAdapter(FlexModelJsonAdapter.class)
    public interface IDisplay extends FlexModel<IDisplay> {
        @Override // com.bytedance.tools.kcp.modelx.runtime.FlexModel, com.bytedance.kmp.gamecp.base.message.model.ITeamPlayApplyListChangeMessage
        /* synthetic */ InterfaceC21248217yn castTo(Class cls);

        @Override // com.bytedance.tools.kcp.modelx.runtime.FlexModel, com.bytedance.kmp.gamecp.base.message.model.ITeamPlayApplyListChangeMessage
        /* synthetic */ InterfaceC21248217yn castToOrNull(Class cls);

        int getScaleHeight();

        int getScaleWidth();
    }

    @JsonAdapter(FlexModelJsonAdapter.class)
    public interface IGameABParams extends FlexModel<IGameABParams> {

        @JsonAdapter(FlexModelJsonAdapter.class)
        public interface IPushBase extends FlexModel<IPushBase> {
            @Override // com.bytedance.tools.kcp.modelx.runtime.FlexModel, com.bytedance.kmp.gamecp.base.message.model.ITeamPlayApplyListChangeMessage
            /* synthetic */ InterfaceC21248217yn castTo(Class cls);

            @Override // com.bytedance.tools.kcp.modelx.runtime.FlexModel, com.bytedance.kmp.gamecp.base.message.model.ITeamPlayApplyListChangeMessage
            /* synthetic */ InterfaceC21248217yn castToOrNull(Class cls);

            IResolutionParams getParams();
        }

        @JsonAdapter(FlexModelJsonAdapter.class)
        public interface IResolutionParams extends FlexModel<IResolutionParams> {
            @Override // com.bytedance.tools.kcp.modelx.runtime.FlexModel, com.bytedance.kmp.gamecp.base.message.model.ITeamPlayApplyListChangeMessage
            /* synthetic */ InterfaceC21248217yn castTo(Class cls);

            @Override // com.bytedance.tools.kcp.modelx.runtime.FlexModel, com.bytedance.kmp.gamecp.base.message.model.ITeamPlayApplyListChangeMessage
            /* synthetic */ InterfaceC21248217yn castToOrNull(Class cls);

            int getDefaultBitrate();

            int getFps();

            int getGopSec();

            int getHeight();

            int getMaxBitrate();

            int getMinBitrate();

            int getWidth();
        }

        @Override // com.bytedance.tools.kcp.modelx.runtime.FlexModel, com.bytedance.kmp.gamecp.base.message.model.ITeamPlayApplyListChangeMessage
        /* synthetic */ InterfaceC21248217yn castTo(Class cls);

        @Override // com.bytedance.tools.kcp.modelx.runtime.FlexModel, com.bytedance.kmp.gamecp.base.message.model.ITeamPlayApplyListChangeMessage
        /* synthetic */ InterfaceC21248217yn castToOrNull(Class cls);

        IPushBase getDefaultResolution();

        IPushBase getHd();

        IPushBase getLd();

        IPushBase getSd();

        IPushBase getUhd();
    }

    @Override // com.bytedance.tools.kcp.modelx.runtime.FlexModel, com.bytedance.kmp.gamecp.base.message.model.ITeamPlayApplyListChangeMessage
    /* synthetic */ InterfaceC21248217yn castTo(Class cls);

    @Override // com.bytedance.tools.kcp.modelx.runtime.FlexModel, com.bytedance.kmp.gamecp.base.message.model.ITeamPlayApplyListChangeMessage
    /* synthetic */ InterfaceC21248217yn castToOrNull(Class cls);

    IQuality getDefaultQuality();

    IPullData getPullData();

    IPushData getPushData();

    List<? extends IQuality> getQualityList();

    String getSize();
}
