package com.ss.android.ugc.aweme.feed.model;

import com.squareup.wire.FieldEncoding;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.ss.android.ugc.aweme.base.model.UrlModel;

/* loaded from: classes2.dex */
public final class ProtobufVisualSearchStructV2Adapter extends ProtoAdapter<VisualSearch> {

    public static final class ProtoBuilder {
        public String entry_text;
        public String visual_search_goods_label;
        public UrlModel visual_search_img;
        public Boolean visual_search_show_entry;
    }

    public ProtobufVisualSearchStructV2Adapter() {
        super(FieldEncoding.LENGTH_DELIMITED, VisualSearch.class);
    }

    public String entry_text(VisualSearch visualSearch) {
        return visualSearch.entryText;
    }

    public String visual_search_goods_label(VisualSearch visualSearch) {
        return visualSearch.visualSearchGoodsLabel;
    }

    public UrlModel visual_search_img(VisualSearch visualSearch) {
        return visualSearch.visualSearchImage;
    }

    public Boolean visual_search_show_entry(VisualSearch visualSearch) {
        return Boolean.valueOf(visualSearch.visualSearchShowEntry);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public int encodedSize(VisualSearch visualSearch) {
        int iEncodedSizeWithTag = ProtoAdapter.BOOL.encodedSizeWithTag(1, visual_search_show_entry(visualSearch));
        ProtoAdapter<String> protoAdapter = ProtoAdapter.STRING;
        return iEncodedSizeWithTag + protoAdapter.encodedSizeWithTag(2, visual_search_goods_label(visualSearch)) + UrlModel.ADAPTER.encodedSizeWithTag(3, visual_search_img(visualSearch)) + protoAdapter.encodedSizeWithTag(4, entry_text(visualSearch));
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.squareup.wire.ProtoAdapter
    public VisualSearch decode(ProtoReader protoReader) {
        ProtoBuilder protoBuilder = new ProtoBuilder();
        long jBeginMessage = protoReader.beginMessage();
        while (true) {
            int iNextTag = protoReader.nextTag();
            if (iNextTag == -1) {
                break;
            }
            if (iNextTag != 1) {
                if (iNextTag != 2) {
                    if (iNextTag != 3) {
                        if (iNextTag != 4) {
                            protoReader.skip();
                        } else {
                            protoBuilder.entry_text = ProtoAdapter.STRING.decode(protoReader);
                        }
                    } else {
                        protoBuilder.visual_search_img = UrlModel.ADAPTER.decode(protoReader);
                    }
                } else {
                    protoBuilder.visual_search_goods_label = ProtoAdapter.STRING.decode(protoReader);
                }
            } else {
                protoBuilder.visual_search_show_entry = ProtoAdapter.BOOL.decode(protoReader);
            }
        }
        protoReader.endMessage(jBeginMessage);
        VisualSearch visualSearch = new VisualSearch();
        Boolean bool = protoBuilder.visual_search_show_entry;
        if (bool != null) {
            visualSearch.visualSearchShowEntry = bool.booleanValue();
        }
        String str = protoBuilder.visual_search_goods_label;
        if (str != null) {
            visualSearch.visualSearchGoodsLabel = str;
        }
        UrlModel urlModel = protoBuilder.visual_search_img;
        if (urlModel != null) {
            visualSearch.visualSearchImage = urlModel;
        }
        String str2 = protoBuilder.entry_text;
        if (str2 != null) {
            visualSearch.entryText = str2;
        }
        return visualSearch;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public void encode(ProtoWriter protoWriter, VisualSearch visualSearch) {
        ProtoAdapter.BOOL.encodeWithTag(protoWriter, 1, visual_search_show_entry(visualSearch));
        ProtoAdapter<String> protoAdapter = ProtoAdapter.STRING;
        protoAdapter.encodeWithTag(protoWriter, 2, visual_search_goods_label(visualSearch));
        UrlModel.ADAPTER.encodeWithTag(protoWriter, 3, visual_search_img(visualSearch));
        protoAdapter.encodeWithTag(protoWriter, 4, entry_text(visualSearch));
    }
}
