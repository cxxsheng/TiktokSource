package com.ss.ugc.aweme;

import com.google.gson.annotations.SerializedName;
import com.squareup.wire.FieldEncoding;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import java.util.List;
import java.util.Objects;
import okio.ByteString;

/* loaded from: classes37.dex */
public final class ItemCommentEggGroup extends Message<ItemCommentEggGroup, Builder> {
    public static final ProtoAdapter<ItemCommentEggGroup> ADAPTER = new ProtoAdapter_ItemCommentEggGroup();
    public static final long serialVersionUID = 0;

    @SerializedName("edit_hint_list")
    @WireField(adapter = "com.ss.ugc.aweme.EditHint#ADAPTER", label = WireField.Label.REPEATED, tag = 1)
    public List<EditHint> editHintList;

    @SerializedName("item_comment_eggs")
    @WireField(adapter = "com.ss.ugc.aweme.ItemCommentEggMaterialData#ADAPTER", label = WireField.Label.REPEATED, tag = 2)
    public List<ItemCommentEggMaterialData> itemCommentEggs;

    public static final class ProtoAdapter_ItemCommentEggGroup extends ProtoAdapter<ItemCommentEggGroup> {
        public ProtoAdapter_ItemCommentEggGroup() {
            super(FieldEncoding.LENGTH_DELIMITED, ItemCommentEggGroup.class);
        }

        @Override // com.squareup.wire.ProtoAdapter
        public int encodedSize(ItemCommentEggGroup itemCommentEggGroup) {
            return EditHint.ADAPTER.asRepeated().encodedSizeWithTag(1, itemCommentEggGroup.editHintList) + ItemCommentEggMaterialData.ADAPTER.asRepeated().encodedSizeWithTag(2, itemCommentEggGroup.itemCommentEggs) + itemCommentEggGroup.unknownFields().size();
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.squareup.wire.ProtoAdapter
        public ItemCommentEggGroup decode(ProtoReader protoReader) {
            Builder builder = new Builder();
            long jBeginMessage = protoReader.beginMessage();
            while (true) {
                int iNextTag = protoReader.nextTag();
                if (iNextTag != -1) {
                    if (iNextTag != 1) {
                        if (iNextTag != 2) {
                            FieldEncoding fieldEncodingPeekFieldEncoding = protoReader.peekFieldEncoding();
                            builder.addUnknownField(iNextTag, fieldEncodingPeekFieldEncoding, fieldEncodingPeekFieldEncoding.rawProtoAdapter().decode(protoReader));
                        } else {
                            builder.item_comment_eggs.add(ItemCommentEggMaterialData.ADAPTER.decode(protoReader));
                        }
                    } else {
                        builder.edit_hint_list.add(EditHint.ADAPTER.decode(protoReader));
                    }
                } else {
                    protoReader.endMessage(jBeginMessage);
                    return builder.build();
                }
            }
        }

        @Override // com.squareup.wire.ProtoAdapter
        public void encode(ProtoWriter protoWriter, ItemCommentEggGroup itemCommentEggGroup) {
            EditHint.ADAPTER.asRepeated().encodeWithTag(protoWriter, 1, itemCommentEggGroup.editHintList);
            ItemCommentEggMaterialData.ADAPTER.asRepeated().encodeWithTag(protoWriter, 2, itemCommentEggGroup.itemCommentEggs);
            protoWriter.writeBytes(itemCommentEggGroup.unknownFields());
        }
    }

    public static final class Builder extends Message.Builder<ItemCommentEggGroup, Builder> {
        public List<EditHint> edit_hint_list = Internal.newMutableList();
        public List<ItemCommentEggMaterialData> item_comment_eggs = Internal.newMutableList();

        @Override // com.squareup.wire.Message.Builder
        public ItemCommentEggGroup build() {
            return new ItemCommentEggGroup(this.edit_hint_list, this.item_comment_eggs, buildUnknownFields());
        }

        public Builder edit_hint_list(List<EditHint> list) {
            Internal.checkElementsNotNull(list);
            this.edit_hint_list = list;
            return this;
        }

        public Builder item_comment_eggs(List<ItemCommentEggMaterialData> list) {
            Internal.checkElementsNotNull(list);
            this.item_comment_eggs = list;
            return this;
        }
    }

    public ItemCommentEggGroup() {
        super(ADAPTER, ByteString.EMPTY);
    }

    public int hashCode() {
        int i = this.hashCode;
        if (i == 0) {
            int iHashCode = unknownFields().hashCode() + Objects.hash(this.editHintList, this.itemCommentEggs);
            this.hashCode = iHashCode;
            return iHashCode;
        }
        return i;
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder builder = new Builder();
        builder.edit_hint_list = Internal.copyOf("editHintList", this.editHintList);
        builder.item_comment_eggs = Internal.copyOf("itemCommentEggs", this.itemCommentEggs);
        builder.addUnknownFields(unknownFields());
        return builder;
    }

    @Override // com.squareup.wire.Message
    public String toString() {
        StringBuilder sb = new StringBuilder();
        List<EditHint> list = this.editHintList;
        if (list != null && !list.isEmpty()) {
            sb.append(", edit_hint_list=");
            sb.append(this.editHintList);
        }
        List<ItemCommentEggMaterialData> list2 = this.itemCommentEggs;
        if (list2 != null && !list2.isEmpty()) {
            sb.append(", item_comment_eggs=");
            sb.append(this.itemCommentEggs);
        }
        sb.replace(0, 2, "ItemCommentEggGroup{");
        sb.append('}');
        return sb.toString();
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof ItemCommentEggGroup)) {
            return false;
        }
        ItemCommentEggGroup itemCommentEggGroup = (ItemCommentEggGroup) obj;
        if (unknownFields().equals(itemCommentEggGroup.unknownFields()) && Internal.equals(this.editHintList, itemCommentEggGroup.editHintList) && Internal.equals(this.itemCommentEggs, itemCommentEggGroup.itemCommentEggs)) {
            return true;
        }
        return false;
    }

    public ItemCommentEggGroup(List<EditHint> list, List<ItemCommentEggMaterialData> list2) {
        this(list, list2, ByteString.EMPTY);
    }

    public ItemCommentEggGroup(List<EditHint> list, List<ItemCommentEggMaterialData> list2, ByteString byteString) {
        super(ADAPTER, byteString);
        this.editHintList = Internal.immutableCopyOf("editHintList", list);
        this.itemCommentEggs = Internal.immutableCopyOf("itemCommentEggs", list2);
    }
}
