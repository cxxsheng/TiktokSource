package com.bytedance.android.livesdkapi.depend.model.live;

import X.C269020AZl;
import X.InterfaceC21248217yn;
import com.bytedance.android.live.api.IImageModel;
import com.bytedance.tools.kcp.modelx.runtime.FlexModel;
import com.bytedance.tools.kcp.modelx.runtime.internal.json.FlexModelTypeAdapterFactory;
import com.google.gson.annotations.JsonAdapter;

@JsonAdapter(FlexModelTypeAdapterFactory.class)
/* loaded from: classes51.dex */
public interface ISpliceLabel extends FlexModel<ISpliceLabel> {
    public static final C269020AZl Companion = new Object() { // from class: X.0AZl
    };

    @Override // com.bytedance.tools.kcp.modelx.runtime.FlexModel, com.bytedance.kmp.gamecp.base.message.model.ITeamPlayApplyListChangeMessage
    /* synthetic */ InterfaceC21248217yn castTo(Class cls);

    @Override // com.bytedance.tools.kcp.modelx.runtime.FlexModel, com.bytedance.kmp.gamecp.base.message.model.ITeamPlayApplyListChangeMessage
    /* synthetic */ InterfaceC21248217yn castToOrNull(Class cls);

    IImageModel getBackground();

    long getBold();

    IImageModel getIcon();

    long getIconHeight();

    long getIconRadius();

    long getIconWidth();

    long getItalic();

    String getText();

    String getTextColor();

    long getTextSize();
}
