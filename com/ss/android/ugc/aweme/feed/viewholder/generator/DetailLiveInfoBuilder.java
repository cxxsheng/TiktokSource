package com.ss.android.ugc.aweme.feed.viewholder.generator;

import X.C02G8;
import X.C1EWD;
import X.InterfaceC922420a0D;
import android.content.Context;
import android.os.Build;
import android.os.Bundle;
import com.bytedance.android.livesdkapi.depend.model.live.CommentaryRoomInfo;
import com.bytedance.android.livesdkapi.depend.model.live.LiveCoreSDKData;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.livesdk.preview.viewmodel.VHPreviewContext;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.feed.adapter.VideoViewHolderProducerParams;
import com.ss.android.ugc.aweme.feed.param.FeedParam;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS320S0000000_22;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes16.dex */
public final class DetailLiveInfoBuilder {
    public final VideoViewHolderProducerParams LIZ;
    public final VHPreviewContext LIZIZ;
    public final Context LIZJ;
    public final Bundle LIZLLL;
    public final Bundle LJ;
    public final Lazy LJFF;
    public final List<InterfaceC922420a0D> LJI;

    public final Bundle LIZIZ() {
        Iterator it = ((ArrayList) this.LJI).iterator();
        while (it.hasNext()) {
            InterfaceC922420a0D interfaceC922420a0D = (InterfaceC922420a0D) it.next();
            Bundle bundleDeepCopy = null;
            if (((Boolean) this.LJFF.getValue()).booleanValue()) {
                Bundle bundle = this.LIZLLL;
                Intrinsics.checkNotNullParameter(bundle, "<this>");
                if (Build.VERSION.SDK_INT >= 26) {
                    bundleDeepCopy = bundle.deepCopy();
                }
            }
            long jCurrentTimeMillis = System.currentTimeMillis();
            interfaceC922420a0D.LIZ(this.LIZ, this.LIZIZ, this.LIZJ);
            interfaceC922420a0D.LIZIZ(this.LIZLLL, this.LJ);
            if (bundleDeepCopy != null) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("deal with ");
                sb.append(interfaceC922420a0D.getClass().getName());
                sb.append("  cost ");
                sb.append(System.currentTimeMillis() - jCurrentTimeMillis);
                sb.append("ms \n ");
                sb.append(C02G8.LIZ(this.LIZLLL, bundleDeepCopy));
                C1EWD.LIZJ(3, "DetailLiveInfoBuilder", StringBuilderCache.release(sb));
            }
        }
        if (((Boolean) this.LJFF.getValue()).booleanValue()) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("deal with ");
            sb2.append(this.LJI);
            sb2.append(" \n BundleInfo: ");
            sb2.append(this.LIZLLL);
            C1EWD.LIZJ(3, "DetailLiveInfoBuilder", StringBuilderCache.release(sb2));
        }
        return this.LIZLLL;
    }

    public final void LIZ(InterfaceC922420a0D generator) {
        Intrinsics.checkNotNullParameter(generator, "generator");
        ((ArrayList) this.LJI).add(generator);
    }

    public final void LIZJ(FeedParam param) {
        Intrinsics.checkNotNullParameter(param, "param");
        String poiLiveEnvParam = param.getPoiLiveEnvParam();
        if (poiLiveEnvParam != null && poiLiveEnvParam.length() != 0) {
            this.LJ.putString("locallife_live_env_params", poiLiveEnvParam);
            param.setPoiLiveEnvParam("");
        }
    }

    public final void LIZLLL(FeedParam param) {
        Intrinsics.checkNotNullParameter(param, "param");
        String poiLiveParam = param.getPoiLiveParam();
        if (poiLiveParam != null && poiLiveParam.length() != 0) {
            this.LJ.putString("locallife_live_params", poiLiveParam);
            param.setPoiLiveParam("");
        }
    }

    public final void LJ(Room room) {
        boolean z;
        String str;
        String str2;
        if (room == null) {
            return;
        }
        LiveCoreSDKData.Extension extension = room.getExtension();
        if (extension != null && extension.layout == 1) {
            z = true;
        } else {
            z = false;
        }
        Bundle bundle = this.LIZLLL;
        if (z) {
            str = ProfileManager.VERSION;
        } else {
            str = "0";
        }
        bundle.putString("is_live_streaming", str);
        if (z) {
            LiveCoreSDKData.Extension extension2 = room.getExtension();
            if (extension2 != null && extension2.displayMode == 0) {
                str2 = "live_streaming_priority";
            } else {
                str2 = "live_streaming_personal_priority";
            }
            this.LIZLLL.putString("streaming_layout", str2);
            CommentaryRoomInfo commentaryRoomInfo = room.commentaryRoomInfo;
            if (commentaryRoomInfo != null) {
                this.LIZLLL.putString("to_anchor_id", commentaryRoomInfo.getUserIdStr());
                this.LIZLLL.putString("to_room_id", String.valueOf(commentaryRoomInfo.roomId));
                this.LIZLLL.putString("to_room_name", commentaryRoomInfo.title);
            }
        }
    }

    public DetailLiveInfoBuilder(VideoViewHolderProducerParams param, VHPreviewContext vhContext, Context context) {
        Intrinsics.checkNotNullParameter(param, "param");
        Intrinsics.checkNotNullParameter(vhContext, "vhContext");
        Intrinsics.checkNotNullParameter(context, "context");
        this.LIZ = param;
        this.LIZIZ = vhContext;
        this.LIZJ = context;
        Bundle bundle = new Bundle();
        this.LIZLLL = bundle;
        Bundle bundle2 = new Bundle();
        bundle.putBundle("live.intent.extra.ENTER_LIVE_EXTRA", bundle2);
        this.LJ = bundle2;
        this.LJFF = LazyKt__LazyJVMKt.lazy(AFLambdaS320S0000000_22.get$arr$(835));
        this.LJI = new ArrayList();
    }
}
