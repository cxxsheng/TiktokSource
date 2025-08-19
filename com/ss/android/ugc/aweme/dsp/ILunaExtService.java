package com.ss.android.ugc.aweme.dsp;

import X.C2189241AfP;
import android.content.Context;
import android.util.AttributeSet;
import com.ss.android.ugc.aweme.dsp.minibar.MinibarView;
import com.ss.android.ugc.aweme.dsp.playerservice.datasource.MDLunaDataSource;
import com.ss.android.ugc.aweme.miniluna.AbsLunaMinibarView;
import com.ss.android.ugc.aweme.miniluna.idl.media.NetFeedItem;
import com.ss.android.ugc.aweme.miniluna.idl.media.NetTrack;
import com.ss.android.ugc.aweme.miniluna.idl.media.Track;
import java.util.Map;

/* loaded from: classes42.dex */
public interface ILunaExtService {
    MinibarView LIZ(Context context, AttributeSet attributeSet, int i, Integer num);

    String LIZIZ(Track track);

    MDLunaDataSource LIZJ(NetFeedItem netFeedItem, String str, C2189241AfP c2189241AfP);

    MDLunaDataSource getMDLunaDataSource(Track track);

    Track getTrack(NetTrack netTrack, Map<String, String> map);

    void initLunaWsService();

    /* loaded from: classes15.dex */
    public static final class DefaultImpls {
        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ Track getTrack$default(ILunaExtService iLunaExtService, NetTrack netTrack, Map map, int i, Object obj) {
            if (obj == null) {
                if ((i & 2) != 0) {
                    map = null;
                }
                return iLunaExtService.getTrack(netTrack, map);
            }
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: getTrack");
        }

        public static /* synthetic */ AbsLunaMinibarView getMiniBarView$default(ILunaExtService iLunaExtService, Context context, AttributeSet attributeSet, int i, Integer num, int i2, Object obj) {
            if (obj == null) {
                if ((i2 & 2) != 0) {
                    attributeSet = null;
                }
                if ((i2 & 4) != 0) {
                    i = 0;
                }
                if ((i2 & 8) != 0) {
                    num = null;
                }
                return iLunaExtService.LIZ(context, attributeSet, i, num);
            }
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: getMiniBarView");
        }
    }
}
