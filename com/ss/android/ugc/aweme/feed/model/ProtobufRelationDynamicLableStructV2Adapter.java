package com.ss.android.ugc.aweme.feed.model;

import androidx.core.view.MotionEventCompat;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.squareup.wire.FieldEncoding;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.internal.Internal;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.utils.GsonProvider;
import com.ss.ugc.aweme.IconsStruct;
import com.ss.ugc.aweme.LabelCommentStruct;
import com.ss.ugc.aweme.LabelIconStruct;
import java.util.List;

/* loaded from: classes44.dex */
public final class ProtobufRelationDynamicLableStructV2Adapter extends ProtoAdapter<RelationDynamicLabel> {

    public static final class ProtoBuilder {
        public LabelCommentStruct comment;
        public Integer count;
        public String extra;
        public LabelIconStruct icon;
        public IconsStruct icon_list;
        public String label_info;
        public String label_info_background_color;
        public UrlModel label_info_background_img;
        public String label_info_background_img_stretch_position;
        public String label_info_color;
        public String label_tag;
        public String label_type;
        public String log_extra;
        public String nickname;
        public String schema;
        public Boolean show_arrow;
        public Integer show_type;
        public Integer sub_type;
        public Long tag_id;
        public Integer type;
        public String user_id;
        public List<RelationLabelUser> user_list = Internal.newMutableList();
    }

    public ProtobufRelationDynamicLableStructV2Adapter() {
        super(FieldEncoding.LENGTH_DELIMITED, RelationDynamicLabel.class);
    }

    public LabelCommentStruct comment(RelationDynamicLabel relationDynamicLabel) {
        return relationDynamicLabel.comment;
    }

    public LabelIconStruct icon(RelationDynamicLabel relationDynamicLabel) {
        return relationDynamicLabel.icon;
    }

    public IconsStruct icon_list(RelationDynamicLabel relationDynamicLabel) {
        return relationDynamicLabel.iconList;
    }

    public String label_info(RelationDynamicLabel relationDynamicLabel) {
        return relationDynamicLabel.labelInfo;
    }

    public String label_info_background_color(RelationDynamicLabel relationDynamicLabel) {
        return relationDynamicLabel.labelInfoBackgroundColor;
    }

    public UrlModel label_info_background_img(RelationDynamicLabel relationDynamicLabel) {
        return relationDynamicLabel.labelInfoBackgroundImage;
    }

    public String label_info_background_img_stretch_position(RelationDynamicLabel relationDynamicLabel) {
        return relationDynamicLabel.labelInfoBackgroundImgStretchPosition;
    }

    public String label_info_color(RelationDynamicLabel relationDynamicLabel) {
        return relationDynamicLabel.labelInfoColor;
    }

    public String label_tag(RelationDynamicLabel relationDynamicLabel) {
        return relationDynamicLabel.labelTag;
    }

    public String label_type(RelationDynamicLabel relationDynamicLabel) {
        return relationDynamicLabel.labelType;
    }

    public String log_extra(RelationDynamicLabel relationDynamicLabel) {
        return relationDynamicLabel.logExtra;
    }

    public String nickname(RelationDynamicLabel relationDynamicLabel) {
        return relationDynamicLabel.nickname;
    }

    public String schema(RelationDynamicLabel relationDynamicLabel) {
        return relationDynamicLabel.schema;
    }

    public Long tag_id(RelationDynamicLabel relationDynamicLabel) {
        return relationDynamicLabel.tagId;
    }

    public String user_id(RelationDynamicLabel relationDynamicLabel) {
        return relationDynamicLabel.userId;
    }

    public List<RelationLabelUser> user_list(RelationDynamicLabel relationDynamicLabel) {
        return relationDynamicLabel.userList;
    }

    public Integer count(RelationDynamicLabel relationDynamicLabel) {
        return Integer.valueOf(relationDynamicLabel.count);
    }

    public Boolean show_arrow(RelationDynamicLabel relationDynamicLabel) {
        return Boolean.valueOf(relationDynamicLabel.showArrow);
    }

    public Integer show_type(RelationDynamicLabel relationDynamicLabel) {
        return Integer.valueOf(relationDynamicLabel.showType);
    }

    public Integer sub_type(RelationDynamicLabel relationDynamicLabel) {
        return Integer.valueOf(relationDynamicLabel.subType);
    }

    public Integer type(RelationDynamicLabel relationDynamicLabel) {
        return Integer.valueOf(relationDynamicLabel.type);
    }

    public String extra(RelationDynamicLabel relationDynamicLabel) {
        return GsonProtectorUtils.toJson(GsonProvider.CC.get().getGson(), relationDynamicLabel.extra);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.squareup.wire.ProtoAdapter
    public RelationDynamicLabel decode(ProtoReader protoReader) {
        ProtoBuilder protoBuilder = new ProtoBuilder();
        long jBeginMessage = protoReader.beginMessage();
        while (true) {
            int iNextTag = protoReader.nextTag();
            if (iNextTag != -1) {
                if (iNextTag != 24) {
                    if (iNextTag != 25) {
                        switch (iNextTag) {
                            case 1:
                                protoBuilder.nickname = ProtoAdapter.STRING.decode(protoReader);
                                break;
                            case 2:
                                protoBuilder.label_info = ProtoAdapter.STRING.decode(protoReader);
                                break;
                            case 3:
                                protoBuilder.count = ProtoAdapter.INT32.decode(protoReader);
                                break;
                            case 4:
                                protoBuilder.user_id = ProtoAdapter.STRING.decode(protoReader);
                                break;
                            case 5:
                                protoBuilder.type = ProtoAdapter.INT32.decode(protoReader);
                                break;
                            case 6:
                                protoBuilder.show_type = ProtoAdapter.INT32.decode(protoReader);
                                break;
                            case 7:
                                protoBuilder.label_info_color = ProtoAdapter.STRING.decode(protoReader);
                                break;
                            case 8:
                                protoBuilder.label_info_background_color = ProtoAdapter.STRING.decode(protoReader);
                                break;
                            case 9:
                                protoBuilder.label_info_background_img = UrlModel.ADAPTER.decode(protoReader);
                                break;
                            case 10:
                                protoBuilder.schema = ProtoAdapter.STRING.decode(protoReader);
                                break;
                            case 11:
                                protoBuilder.label_info_background_img_stretch_position = ProtoAdapter.STRING.decode(protoReader);
                                break;
                            case 12:
                                protoBuilder.label_tag = ProtoAdapter.STRING.decode(protoReader);
                                break;
                            case 13:
                                protoBuilder.label_type = ProtoAdapter.STRING.decode(protoReader);
                                break;
                            case 14:
                                protoBuilder.tag_id = ProtoAdapter.INT64.decode(protoReader);
                                break;
                            case 15:
                                protoBuilder.user_list.add(RelationLabelUser.ADAPTER.decode(protoReader));
                                break;
                            case 16:
                                protoBuilder.extra = ProtoAdapter.STRING.decode(protoReader);
                                break;
                            case MotionEventCompat.AXIS_LTRIGGER /* 17 */:
                                protoBuilder.sub_type = ProtoAdapter.INT32.decode(protoReader);
                                break;
                            case 18:
                                protoBuilder.log_extra = ProtoAdapter.STRING.decode(protoReader);
                                break;
                            case 19:
                                protoBuilder.icon = LabelIconStruct.ADAPTER.decode(protoReader);
                                break;
                            case 20:
                                protoBuilder.comment = LabelCommentStruct.ADAPTER.decode(protoReader);
                                break;
                            default:
                                protoReader.skip();
                                break;
                        }
                    } else {
                        protoBuilder.show_arrow = ProtoAdapter.BOOL.decode(protoReader);
                    }
                } else {
                    protoBuilder.icon_list = IconsStruct.ADAPTER.decode(protoReader);
                }
            } else {
                protoReader.endMessage(jBeginMessage);
                RelationDynamicLabel relationDynamicLabel = new RelationDynamicLabel();
                String str = protoBuilder.nickname;
                if (str != null) {
                    relationDynamicLabel.nickname = str;
                }
                String str2 = protoBuilder.label_info;
                if (str2 != null) {
                    relationDynamicLabel.labelInfo = str2;
                }
                Integer num = protoBuilder.count;
                if (num != null) {
                    relationDynamicLabel.count = num.intValue();
                }
                String str3 = protoBuilder.user_id;
                if (str3 != null) {
                    relationDynamicLabel.userId = str3;
                }
                Integer num2 = protoBuilder.type;
                if (num2 != null) {
                    relationDynamicLabel.type = num2.intValue();
                }
                Integer num3 = protoBuilder.show_type;
                if (num3 != null) {
                    relationDynamicLabel.showType = num3.intValue();
                }
                String str4 = protoBuilder.label_info_color;
                if (str4 != null) {
                    relationDynamicLabel.labelInfoColor = str4;
                }
                String str5 = protoBuilder.label_info_background_color;
                if (str5 != null) {
                    relationDynamicLabel.labelInfoBackgroundColor = str5;
                }
                UrlModel urlModel = protoBuilder.label_info_background_img;
                if (urlModel != null) {
                    relationDynamicLabel.labelInfoBackgroundImage = urlModel;
                }
                String str6 = protoBuilder.schema;
                if (str6 != null) {
                    relationDynamicLabel.schema = str6;
                }
                String str7 = protoBuilder.label_info_background_img_stretch_position;
                if (str7 != null) {
                    relationDynamicLabel.labelInfoBackgroundImgStretchPosition = str7;
                }
                String str8 = protoBuilder.label_tag;
                if (str8 != null) {
                    relationDynamicLabel.labelTag = str8;
                }
                String str9 = protoBuilder.label_type;
                if (str9 != null) {
                    relationDynamicLabel.labelType = str9;
                }
                Long l = protoBuilder.tag_id;
                if (l != null) {
                    relationDynamicLabel.tagId = l;
                }
                List<RelationLabelUser> list = protoBuilder.user_list;
                if (list != null) {
                    relationDynamicLabel.userList = list;
                }
                if (protoBuilder.extra != null) {
                    relationDynamicLabel.extra = (RelationLabelExtra) GsonProtectorUtils.fromJson(GsonProvider.CC.get().getGson(), protoBuilder.extra, RelationLabelExtra.class);
                }
                Integer num4 = protoBuilder.sub_type;
                if (num4 != null) {
                    relationDynamicLabel.subType = num4.intValue();
                }
                String str10 = protoBuilder.log_extra;
                if (str10 != null) {
                    relationDynamicLabel.logExtra = str10;
                }
                LabelIconStruct labelIconStruct = protoBuilder.icon;
                if (labelIconStruct != null) {
                    relationDynamicLabel.icon = labelIconStruct;
                }
                LabelCommentStruct labelCommentStruct = protoBuilder.comment;
                if (labelCommentStruct != null) {
                    relationDynamicLabel.comment = labelCommentStruct;
                }
                IconsStruct iconsStruct = protoBuilder.icon_list;
                if (iconsStruct != null) {
                    relationDynamicLabel.iconList = iconsStruct;
                }
                Boolean bool = protoBuilder.show_arrow;
                if (bool != null) {
                    relationDynamicLabel.showArrow = bool.booleanValue();
                }
                return relationDynamicLabel;
            }
        }
    }

    @Override // com.squareup.wire.ProtoAdapter
    public int encodedSize(RelationDynamicLabel relationDynamicLabel) {
        ProtoAdapter<String> protoAdapter = ProtoAdapter.STRING;
        int iEncodedSizeWithTag = protoAdapter.encodedSizeWithTag(1, nickname(relationDynamicLabel)) + protoAdapter.encodedSizeWithTag(2, label_info(relationDynamicLabel));
        ProtoAdapter<Integer> protoAdapter2 = ProtoAdapter.INT32;
        return iEncodedSizeWithTag + protoAdapter2.encodedSizeWithTag(3, count(relationDynamicLabel)) + protoAdapter.encodedSizeWithTag(4, user_id(relationDynamicLabel)) + protoAdapter2.encodedSizeWithTag(5, type(relationDynamicLabel)) + protoAdapter2.encodedSizeWithTag(6, show_type(relationDynamicLabel)) + protoAdapter.encodedSizeWithTag(7, label_info_color(relationDynamicLabel)) + protoAdapter.encodedSizeWithTag(8, label_info_background_color(relationDynamicLabel)) + UrlModel.ADAPTER.encodedSizeWithTag(9, label_info_background_img(relationDynamicLabel)) + protoAdapter.encodedSizeWithTag(10, schema(relationDynamicLabel)) + protoAdapter.encodedSizeWithTag(11, label_info_background_img_stretch_position(relationDynamicLabel)) + protoAdapter.encodedSizeWithTag(12, label_tag(relationDynamicLabel)) + protoAdapter.encodedSizeWithTag(13, label_type(relationDynamicLabel)) + ProtoAdapter.INT64.encodedSizeWithTag(14, tag_id(relationDynamicLabel)) + RelationLabelUser.ADAPTER.asRepeated().encodedSizeWithTag(15, user_list(relationDynamicLabel)) + protoAdapter.encodedSizeWithTag(16, extra(relationDynamicLabel)) + protoAdapter2.encodedSizeWithTag(17, sub_type(relationDynamicLabel)) + protoAdapter.encodedSizeWithTag(18, log_extra(relationDynamicLabel)) + LabelIconStruct.ADAPTER.encodedSizeWithTag(19, icon(relationDynamicLabel)) + LabelCommentStruct.ADAPTER.encodedSizeWithTag(20, comment(relationDynamicLabel)) + IconsStruct.ADAPTER.encodedSizeWithTag(24, icon_list(relationDynamicLabel)) + ProtoAdapter.BOOL.encodedSizeWithTag(25, show_arrow(relationDynamicLabel));
    }

    @Override // com.squareup.wire.ProtoAdapter
    public void encode(ProtoWriter protoWriter, RelationDynamicLabel relationDynamicLabel) {
        ProtoAdapter<String> protoAdapter = ProtoAdapter.STRING;
        protoAdapter.encodeWithTag(protoWriter, 1, nickname(relationDynamicLabel));
        protoAdapter.encodeWithTag(protoWriter, 2, label_info(relationDynamicLabel));
        ProtoAdapter<Integer> protoAdapter2 = ProtoAdapter.INT32;
        protoAdapter2.encodeWithTag(protoWriter, 3, count(relationDynamicLabel));
        protoAdapter.encodeWithTag(protoWriter, 4, user_id(relationDynamicLabel));
        protoAdapter2.encodeWithTag(protoWriter, 5, type(relationDynamicLabel));
        protoAdapter2.encodeWithTag(protoWriter, 6, show_type(relationDynamicLabel));
        protoAdapter.encodeWithTag(protoWriter, 7, label_info_color(relationDynamicLabel));
        protoAdapter.encodeWithTag(protoWriter, 8, label_info_background_color(relationDynamicLabel));
        UrlModel.ADAPTER.encodeWithTag(protoWriter, 9, label_info_background_img(relationDynamicLabel));
        protoAdapter.encodeWithTag(protoWriter, 10, schema(relationDynamicLabel));
        protoAdapter.encodeWithTag(protoWriter, 11, label_info_background_img_stretch_position(relationDynamicLabel));
        protoAdapter.encodeWithTag(protoWriter, 12, label_tag(relationDynamicLabel));
        protoAdapter.encodeWithTag(protoWriter, 13, label_type(relationDynamicLabel));
        ProtoAdapter.INT64.encodeWithTag(protoWriter, 14, tag_id(relationDynamicLabel));
        RelationLabelUser.ADAPTER.asRepeated().encodeWithTag(protoWriter, 15, user_list(relationDynamicLabel));
        protoAdapter.encodeWithTag(protoWriter, 16, extra(relationDynamicLabel));
        protoAdapter2.encodeWithTag(protoWriter, 17, sub_type(relationDynamicLabel));
        protoAdapter.encodeWithTag(protoWriter, 18, log_extra(relationDynamicLabel));
        LabelIconStruct.ADAPTER.encodeWithTag(protoWriter, 19, icon(relationDynamicLabel));
        LabelCommentStruct.ADAPTER.encodeWithTag(protoWriter, 20, comment(relationDynamicLabel));
        IconsStruct.ADAPTER.encodeWithTag(protoWriter, 24, icon_list(relationDynamicLabel));
        ProtoAdapter.BOOL.encodeWithTag(protoWriter, 25, show_arrow(relationDynamicLabel));
    }
}
