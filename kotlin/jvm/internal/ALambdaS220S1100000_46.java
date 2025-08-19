package kotlin.jvm.internal;

import X.C1BN7;
import X.C1BTG;
import X.C1BVU;
import X.C1BW5;
import X.C1BXW;
import android.os.Bundle;
import android.view.Surface;
import android.view.ViewParent;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.homepage.tab.bottom.MPFBottomTabComponent;
import com.ss.android.ugc.aweme.homepage.tab.top.MFTopTabComponent;
import com.ss.android.ugc.aweme.im.sdk.chat.model.GroupSplitBillContent;
import com.ss.android.ugc.aweme.im.sdk.relations.ImFullVideoActivity;
import com.ss.android.ugc.aweme.im.sdk.relations.ImFullVideoSurfaceView;
import com.ss.android.ugc.aweme.miniluna.collection.MDLunaCollectFragment;
import com.ss.android.ugc.aweme.musiclist.PlaybackStatus;
import com.ss.android.ugc.aweme.xsearch.music.LynxSearchMusic;
import com.ss.android.ugc.aweme.xsearch.music.SearchMusicForLynx;
import com.ss.ttvideoengine.TTVideoEngine;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import org.json.JSONObject;

/* loaded from: classes42.dex */
public class ALambdaS220S1100000_46 extends Lambda implements Function0 {
    public final int $t;
    public Object l1;
    public String s0;

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Object invoke() {
        switch (this.$t) {
            case 0:
                return invoke$0(this);
            case 1:
                return invoke$1(this);
            case 2:
                return invoke$2(this);
            case 3:
                return invoke$3(this);
            case 4:
                return invoke$4(this);
            case 5:
                return invoke$5(this);
            case 6:
                return invoke$6(this);
            case 7:
                return invoke$7(this);
            case 8:
                return invoke$8(this);
            case 9:
                return invoke$9(this);
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS220S1100000_46 aLambdaS220S1100000_46) {
        ((MDLunaCollectFragment) aLambdaS220S1100000_46.l1).co(aLambdaS220S1100000_46.s0, true);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS220S1100000_46 aLambdaS220S1100000_46) {
        C1BW5 c1bw5;
        ViewParent viewParentLLILIL = ((MPFBottomTabComponent) aLambdaS220S1100000_46.l1).LLILIL(aLambdaS220S1100000_46.s0);
        if ((viewParentLLILIL instanceof C1BW5) && (c1bw5 = (C1BW5) viewParentLLILIL) != null) {
            c1bw5.LIZ();
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS220S1100000_46 aLambdaS220S1100000_46) {
        C1BN7 c1bn7 = (C1BN7) aLambdaS220S1100000_46.l1;
        Bundle bundle = new Bundle();
        bundle.putString("pre_tab_id", aLambdaS220S1100000_46.s0);
        c1bn7.LJIILL(bundle);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$5(ALambdaS220S1100000_46 aLambdaS220S1100000_46) {
        C1BVU c1bvuLLIILZL = ((MFTopTabComponent) aLambdaS220S1100000_46.l1).LLIILZL(aLambdaS220S1100000_46.s0);
        if (c1bvuLLIILZL != null) {
            c1bvuLLIILZL.B4(true);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$7(ALambdaS220S1100000_46 aLambdaS220S1100000_46) {
        return Integer.valueOf(new JSONObject(((GroupSplitBillContent) aLambdaS220S1100000_46.l1).getAmountInfo()).optInt(aLambdaS220S1100000_46.s0, -1));
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS220S1100000_46 aLambdaS220S1100000_46) {
        C1BXW c1bxw = ((MPFBottomTabComponent) aLambdaS220S1100000_46.l1).y;
        if (c1bxw != null) {
            String tabId = aLambdaS220S1100000_46.s0;
            Intrinsics.checkNotNullParameter(tabId, "tabId");
            List list = (List) ((LinkedHashMap) c1bxw.LJ).get(tabId);
            if (list != null) {
                list.clear();
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$4(ALambdaS220S1100000_46 aLambdaS220S1100000_46) {
        C1BXW c1bxw = ((MFTopTabComponent) aLambdaS220S1100000_46.l1).w;
        if (c1bxw != null) {
            String tabId = aLambdaS220S1100000_46.s0;
            Intrinsics.checkNotNullParameter(tabId, "tabId");
            List list = (List) ((LinkedHashMap) c1bxw.LJ).get(tabId);
            if (list != null) {
                list.clear();
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$6(ALambdaS220S1100000_46 aLambdaS220S1100000_46) {
        MFTopTabComponent mFTopTabComponent = (MFTopTabComponent) aLambdaS220S1100000_46.l1;
        String str = aLambdaS220S1100000_46.s0;
        mFTopTabComponent.getClass();
        C1BTG c1btg = C1BTG.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("hideAnimation tabId=");
        sb.append(str);
        c1btg.LIZLLL("MFTopTabComponent", StringBuilderCache.release(sb));
        C1BVU c1bvuLLIILZL = mFTopTabComponent.LLIILZL(str);
        if (c1bvuLLIILZL != null) {
            c1bvuLLIILZL.LIZ();
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$8(ALambdaS220S1100000_46 aLambdaS220S1100000_46) {
        Surface surface;
        ImFullVideoActivity imFullVideoActivity = (ImFullVideoActivity) aLambdaS220S1100000_46.l1;
        TTVideoEngine tTVideoEngine = imFullVideoActivity.a;
        if (tTVideoEngine != null) {
            ImFullVideoSurfaceView imFullVideoSurfaceView = imFullVideoActivity.e;
            if (imFullVideoSurfaceView != null) {
                surface = imFullVideoSurfaceView.getSurface();
            } else {
                surface = null;
            }
            tTVideoEngine.setSurface(surface);
        }
        TTVideoEngine tTVideoEngine2 = ((ImFullVideoActivity) aLambdaS220S1100000_46.l1).a;
        if (tTVideoEngine2 != null) {
            tTVideoEngine2.setDirectURL(aLambdaS220S1100000_46.s0);
        }
        TTVideoEngine tTVideoEngine3 = ((ImFullVideoActivity) aLambdaS220S1100000_46.l1).a;
        if (tTVideoEngine3 != null) {
            tTVideoEngine3.play();
        }
        ((ImFullVideoActivity) aLambdaS220S1100000_46.l1).b = true;
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$9(ALambdaS220S1100000_46 aLambdaS220S1100000_46) {
        ((SearchMusicForLynx) ((LynxSearchMusic) aLambdaS220S1100000_46.l1).mView).setSessionId(Integer.parseInt(aLambdaS220S1100000_46.s0));
        ((SearchMusicForLynx) ((LynxSearchMusic) aLambdaS220S1100000_46.l1).mView).getMusicListPlayerController().LJJIII(PlaybackStatus.STOPPED);
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS220S1100000_46(ImFullVideoActivity imFullVideoActivity, String str, int i) {
        super(0);
        this.$t = i;
        this.l1 = imFullVideoActivity;
        this.s0 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS220S1100000_46(MPFBottomTabComponent mPFBottomTabComponent, String str, int i) {
        super(0);
        this.$t = i;
        this.l1 = mPFBottomTabComponent;
        this.s0 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS220S1100000_46(LynxSearchMusic lynxSearchMusic, String str, int i) {
        super(0);
        this.$t = i;
        this.l1 = lynxSearchMusic;
        this.s0 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS220S1100000_46(GroupSplitBillContent groupSplitBillContent, String str, int i) {
        super(0);
        this.$t = i;
        this.l1 = groupSplitBillContent;
        this.s0 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS220S1100000_46(C1BN7 c1bn7, String str, int i) {
        super(0);
        this.$t = i;
        this.l1 = c1bn7;
        this.s0 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS220S1100000_46(MDLunaCollectFragment mDLunaCollectFragment, String str, int i) {
        super(0);
        this.$t = i;
        this.l1 = mDLunaCollectFragment;
        this.s0 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS220S1100000_46(MFTopTabComponent mFTopTabComponent, String str, int i) {
        super(0);
        this.$t = i;
        this.l1 = mFTopTabComponent;
        this.s0 = str;
    }
}
