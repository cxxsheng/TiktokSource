package com.ss.android.ugc.aweme.search.caption;

import X.C1918450zui;
import com.squareup.wire.FieldEncoding;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import java.util.List;

/* loaded from: classes33.dex */
public final class ProtobufLinkMatchStructV2Adapter extends ProtoAdapter<LinkMatch> {
    public ProtobufLinkMatchStructV2Adapter() {
        super(FieldEncoding.LENGTH_DELIMITED, LinkMatch.class);
    }

    public CaptionAnchor caption_anchor(LinkMatch linkMatch) {
        return linkMatch.captionAnchor;
    }

    public CaptionInfo caption_info(LinkMatch linkMatch) {
        return linkMatch.captionInfo;
    }

    public List<MatchInfo> match_info(LinkMatch linkMatch) {
        return linkMatch.matchInfoList;
    }

    public Integer query_limit(LinkMatch linkMatch) {
        return Integer.valueOf(linkMatch.queryLimit);
    }

    public Integer total_limit(LinkMatch linkMatch) {
        return Integer.valueOf(linkMatch.totalLimit);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public int encodedSize(LinkMatch linkMatch) {
        ProtoAdapter<Integer> protoAdapter = ProtoAdapter.INT32;
        return protoAdapter.encodedSizeWithTag(1, total_limit(linkMatch)) + protoAdapter.encodedSizeWithTag(2, query_limit(linkMatch)) + MatchInfo.ADAPTER.asRepeated().encodedSizeWithTag(3, match_info(linkMatch)) + CaptionInfo.ADAPTER.encodedSizeWithTag(4, caption_info(linkMatch)) + CaptionAnchor.ADAPTER.encodedSizeWithTag(5, caption_anchor(linkMatch));
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.squareup.wire.ProtoAdapter
    public LinkMatch decode(ProtoReader protoReader) {
        C1918450zui c1918450zui = new C1918450zui();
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
                            if (iNextTag != 5) {
                                protoReader.skip();
                            } else {
                                c1918450zui.LJ = CaptionAnchor.ADAPTER.decode(protoReader);
                            }
                        } else {
                            c1918450zui.LIZLLL = CaptionInfo.ADAPTER.decode(protoReader);
                        }
                    } else {
                        c1918450zui.LIZJ.add(MatchInfo.ADAPTER.decode(protoReader));
                    }
                } else {
                    c1918450zui.LIZIZ = ProtoAdapter.INT32.decode(protoReader);
                }
            } else {
                c1918450zui.LIZ = ProtoAdapter.INT32.decode(protoReader);
            }
        }
        protoReader.endMessage(jBeginMessage);
        LinkMatch linkMatch = new LinkMatch();
        Integer num = c1918450zui.LIZ;
        if (num != null) {
            linkMatch.totalLimit = num.intValue();
        }
        Integer num2 = c1918450zui.LIZIZ;
        if (num2 != null) {
            linkMatch.queryLimit = num2.intValue();
        }
        List<MatchInfo> list = c1918450zui.LIZJ;
        if (list != null) {
            linkMatch.matchInfoList = list;
        }
        CaptionInfo captionInfo = c1918450zui.LIZLLL;
        if (captionInfo != null) {
            linkMatch.captionInfo = captionInfo;
        }
        CaptionAnchor captionAnchor = c1918450zui.LJ;
        if (captionAnchor != null) {
            linkMatch.captionAnchor = captionAnchor;
        }
        return linkMatch;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public void encode(ProtoWriter protoWriter, LinkMatch linkMatch) {
        ProtoAdapter<Integer> protoAdapter = ProtoAdapter.INT32;
        protoAdapter.encodeWithTag(protoWriter, 1, total_limit(linkMatch));
        protoAdapter.encodeWithTag(protoWriter, 2, query_limit(linkMatch));
        MatchInfo.ADAPTER.asRepeated().encodeWithTag(protoWriter, 3, match_info(linkMatch));
        CaptionInfo.ADAPTER.encodeWithTag(protoWriter, 4, caption_info(linkMatch));
        CaptionAnchor.ADAPTER.encodeWithTag(protoWriter, 5, caption_anchor(linkMatch));
    }
}
