package com.bytedance.android.livesdk.message.model;

import X.C07WH;
import X.C259970A0q;
import com.bytedance.android.livesdk.chatroom.model.RoomTextBgStyle;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.bytedance.tools.kcp.modelx.runtime.FlexModelBase;
import com.bytedance.tools.kcp.modelx.runtime.NullableCachedModelProperty;
import com.bytedance.tools.kcp.modelx.runtime.internal.json.FlexModelTypeAdapterFactory;
import com.google.gson.annotations.JsonAdapter;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

@JsonAdapter(FlexModelTypeAdapterFactory.class)
/* loaded from: classes51.dex */
public class RoomTextBgFlexImpl extends FlexModelBase<RoomTextBg> implements RoomTextBg, C07WH {
    public String description;
    public RoomTextBgStyle descriptionStyle;
    public NullableCachedModelProperty<RoomTextBgStyle> descriptionStyleDelegate;
    public long id;
    public String showId;
    public String title;
    public RoomTextBgStyle titleStyle;
    public NullableCachedModelProperty<RoomTextBgStyle> titleStyleDelegate;
    public long version;

    @Override // com.bytedance.android.livesdk.message.model.RoomTextBg
    public RoomTextBgStyle getDescriptionStyle() {
        return this.descriptionStyleDelegate.getValue();
    }

    @Override // com.bytedance.android.livesdk.message.model.RoomTextBg
    public RoomTextBgStyle getTitleStyle() {
        return this.titleStyleDelegate.getValue();
    }

    @Override // com.bytedance.android.livesdk.message.model.RoomTextBg
    public void setDescriptionStyle(RoomTextBgStyle roomTextBgStyle) {
        this.descriptionStyleDelegate.setValue(roomTextBgStyle);
    }

    @Override // com.bytedance.android.livesdk.message.model.RoomTextBg
    public void setTitleStyle(RoomTextBgStyle roomTextBgStyle) {
        this.titleStyleDelegate.setValue(roomTextBgStyle);
    }

    @Override // com.bytedance.android.livesdk.message.model.RoomTextBg
    public String getDescription() {
        FlexDataNode dataNode = getDataNode();
        RoomTextBg.Companion.getClass();
        return (String) dataNode.get(C259970A0q.LIZLLL, null);
    }

    @Override // com.bytedance.android.livesdk.message.model.RoomTextBg
    public long getId() {
        FlexDataNode dataNode = getDataNode();
        RoomTextBg.Companion.getClass();
        return ((Long) dataNode.get(C259970A0q.LIZIZ, 0L)).longValue();
    }

    @Override // com.bytedance.android.livesdk.message.model.RoomTextBg
    public String getShowId() {
        FlexDataNode dataNode = getDataNode();
        RoomTextBg.Companion.getClass();
        return (String) dataNode.get(C259970A0q.LJII, null);
    }

    @Override // com.bytedance.android.livesdk.message.model.RoomTextBg
    public String getTitle() {
        FlexDataNode dataNode = getDataNode();
        RoomTextBg.Companion.getClass();
        return (String) dataNode.get(C259970A0q.LIZJ, null);
    }

    @Override // com.bytedance.android.livesdk.message.model.RoomTextBg
    public long getVersion() {
        FlexDataNode dataNode = getDataNode();
        RoomTextBg.Companion.getClass();
        return ((Long) dataNode.get(C259970A0q.LJI, 0L)).longValue();
    }

    public RoomTextBgFlexImpl() {
        super(Reflection.getOrCreateKotlinClass(RoomTextBg.class));
        RoomTextBg.Companion.getClass();
        this.titleStyleDelegate = new NullableCachedModelProperty<>(getDataNode(), C259970A0q.LJ, null);
        this.descriptionStyleDelegate = new NullableCachedModelProperty<>(getDataNode(), C259970A0q.LJFF, null);
    }

    @Override // com.bytedance.android.livesdk.message.model.RoomTextBg
    public void setDescription(String str) {
        FlexDataNode dataNode = getDataNode();
        RoomTextBg.Companion.getClass();
        dataNode.set(C259970A0q.LIZLLL, str);
    }

    @Override // com.bytedance.android.livesdk.message.model.RoomTextBg
    public void setShowId(String str) {
        FlexDataNode dataNode = getDataNode();
        RoomTextBg.Companion.getClass();
        dataNode.set(C259970A0q.LJII, str);
    }

    @Override // com.bytedance.android.livesdk.message.model.RoomTextBg
    public void setTitle(String str) {
        FlexDataNode dataNode = getDataNode();
        RoomTextBg.Companion.getClass();
        dataNode.set(C259970A0q.LIZJ, str);
    }

    @Override // com.bytedance.android.livesdk.message.model.RoomTextBg
    public void setId(long j) {
        FlexDataNode dataNode = getDataNode();
        RoomTextBg.Companion.getClass();
        dataNode.set(C259970A0q.LIZIZ, Long.valueOf(j));
    }

    @Override // com.bytedance.android.livesdk.message.model.RoomTextBg
    public void setVersion(long j) {
        FlexDataNode dataNode = getDataNode();
        RoomTextBg.Companion.getClass();
        dataNode.set(C259970A0q.LJI, Long.valueOf(j));
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public RoomTextBgFlexImpl(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        RoomTextBg.Companion.getClass();
        this.titleStyleDelegate = new NullableCachedModelProperty<>(getDataNode(), C259970A0q.LJ, null);
        this.descriptionStyleDelegate = new NullableCachedModelProperty<>(getDataNode(), C259970A0q.LJFF, null);
        getDataNode().initWith(reader, C259970A0q.LJIIIIZZ);
    }
}
