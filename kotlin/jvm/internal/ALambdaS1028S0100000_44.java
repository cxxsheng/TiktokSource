package kotlin.jvm.internal;

import X.C1233110i5K;
import X.C19GS;
import X.C21618419cJ;
import X.C21618719cM;
import X.C786380UmH;
import X.C936340aMf;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.commercialize.xigua.xgvideo.UILynxXGVideoView;
import com.ss.android.ugc.aweme.feed.cocreate.live.CoCreateFetcherExp;
import com.ss.android.ugc.aweme.feed.cocreate.panel.CoCreatorPanel;
import com.ss.android.ugc.aweme.live.feedpage.LiveStateManagerV2;
import com.ss.android.ugc.aweme.live_ad.model.LiveAdItem;
import com.ss.android.ugc.aweme.live_ad.model.WindmillBackendResp;
import com.ss.android.ugc.aweme.live_ad.store.LiveAdDataViewModel;
import com.ss.ugc.aweme.CoCreatorStruct;
import com.ss.ugc.aweme.CooperationInfoStruct;
import com.ss.ugc.aweme.LiveRoomStruct;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function3;

/* loaded from: classes40.dex */
public class ALambdaS1028S0100000_44 extends Lambda implements Function3 {
    public final int $t;
    public Object l0;

    @Override // kotlin.jvm.functions.Function3
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
        switch (this.$t) {
            case 0:
                return invoke$0(this, obj, obj2, obj3);
            case 1:
                return invoke$1(this, obj, obj2, obj3);
            case 2:
                return invoke$2(this, obj, obj2, obj3);
            default:
                return null;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS1028S0100000_44(CoCreatorPanel coCreatorPanel, int i) {
        super(3);
        this.$t = i;
        this.l0 = coCreatorPanel;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS1028S0100000_44(C19GS c19gs, int i) {
        super(3);
        this.$t = i;
        this.l0 = c19gs;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS1028S0100000_44(UILynxXGVideoView uILynxXGVideoView, int i) {
        super(3);
        this.$t = i;
        this.l0 = uILynxXGVideoView;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS1028S0100000_44 aLambdaS1028S0100000_44, Object obj, Object obj2, Object obj3) {
        String data;
        String data2;
        LiveAdItem liveAdItemBl1;
        WindmillBackendResp windmillBackendResp = (WindmillBackendResp) obj;
        C936340aMf.LIZ("AudienceEntry", "on backend response");
        LiveAdDataViewModel liveAdDataViewModelLJIIJ = ((C19GS) aLambdaS1028S0100000_44.l0).LJIIJ();
        if (liveAdDataViewModelLJIIJ != null && liveAdDataViewModelLJIIJ.e != LiveAdDataViewModel.UpdateDataFrom.NONE) {
            C936340aMf.LIZ("AudienceEntry", "on backend response, but viewModel already has data");
        } else {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("backend response: ");
            if (windmillBackendResp == null || (data = windmillBackendResp.getData()) == null) {
                data = "empty data";
            }
            sb.append(data);
            C936340aMf.LIZ("AudienceEntry", StringBuilderCache.release(sb));
            C936340aMf.LIZ("AudienceEntry", "backend try save to the viewModel");
            if (windmillBackendResp != null && (data2 = windmillBackendResp.getData()) != null) {
                C19GS c19gs = (C19GS) aLambdaS1028S0100000_44.l0;
                c19gs.f = true;
                if (c19gs.LJIIJ() != null) {
                    liveAdItemBl1 = LiveAdDataViewModel.bl1(C1233110i5K.LIZ(c19gs.LJIILLIIL()), data2);
                } else {
                    liveAdItemBl1 = null;
                }
                LiveAdDataViewModel liveAdDataViewModelLJIIJ2 = c19gs.LJIIJ();
                if (liveAdDataViewModelLJIIJ2 != null) {
                    liveAdDataViewModelLJIIJ2.dl1(liveAdItemBl1, LiveAdDataViewModel.UpdateDataFrom.BACKEND);
                }
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
    java.lang.NullPointerException
     */
    /* JADX WARN: Removed duplicated region for block: B:4:0x0021  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$0(kotlin.jvm.internal.ALambdaS1028S0100000_44 r3, java.lang.Object r4, java.lang.Object r5, java.lang.Object r6) {
        /*
            java.lang.String r4 = (java.lang.String) r4
            java.util.Map r5 = (java.util.Map) r5
            X.19Pi r6 = (X.InterfaceC21576319Pi) r6
            java.lang.String r0 = "state"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r4, r0)
            java.lang.String r0 = "data"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r5, r0)
            java.lang.String r0 = "<unused var>"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r6, r0)
            java.util.HashMap r1 = new java.util.HashMap
            r1.<init>()
            int r0 = r4.hashCode()
            switch(r0) {
                case -1433717972: goto L3f;
                case -1349867671: goto L4a;
                case -1340212393: goto L55;
                case -1138330660: goto L60;
                case -1058637547: goto L6b;
                case -1013054029: goto L76;
                case -791366299: goto L81;
                case 369003370: goto L8c;
                case 1040731948: goto L97;
                case 1177304361: goto La2;
                default: goto L21;
            }
        L21:
            java.lang.String r2 = ""
        L23:
            r5 = r1
        L24:
            java.lang.Object r0 = r3.l0
            com.ss.android.ugc.aweme.commercialize.xigua.xgvideo.UILynxXGVideoView r0 = (com.ss.android.ugc.aweme.commercialize.xigua.xgvideo.UILynxXGVideoView) r0
            X.0quO r0 = r0.LJ
            X.0wwj r1 = r0.LIZ
            int r0 = r2.length()
            if (r0 <= 0) goto L3c
            if (r1 == 0) goto L3c
            X.0BkT r0 = new X.0BkT
            r0.<init>(r2, r5)
            r1.LIZ(r0)
        L3c:
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            return r0
        L3f:
            java.lang.String r0 = "onCompleted"
            boolean r0 = r4.equals(r0)
            if (r0 == 0) goto L21
            java.lang.String r2 = "ended"
            goto L24
        L4a:
            java.lang.String r0 = "onError"
            boolean r0 = r4.equals(r0)
            if (r0 == 0) goto L21
            java.lang.String r2 = "error"
            goto L24
        L55:
            java.lang.String r0 = "onPause"
            boolean r0 = r4.equals(r0)
            if (r0 == 0) goto L21
            java.lang.String r2 = "pause"
            goto L23
        L60:
            java.lang.String r0 = "onFirstFrame"
            boolean r0 = r4.equals(r0)
            if (r0 == 0) goto L21
            java.lang.String r2 = "firstframe"
            goto L24
        L6b:
            java.lang.String r0 = "onProgressUpdate"
            boolean r0 = r4.equals(r0)
            if (r0 == 0) goto L21
            java.lang.String r2 = "progressupdate"
            goto L24
        L76:
            java.lang.String r0 = "onPlay"
            boolean r0 = r4.equals(r0)
            if (r0 == 0) goto L21
            java.lang.String r2 = "play"
            goto L23
        L81:
            java.lang.String r0 = "onToolbarStateChange"
            boolean r0 = r4.equals(r0)
            if (r0 == 0) goto L21
            java.lang.String r2 = "playercontrolshow"
            goto L24
        L8c:
            java.lang.String r0 = "onFullScreenChange"
            boolean r0 = r4.equals(r0)
            if (r0 == 0) goto L21
            java.lang.String r2 = "fullscreenchange"
            goto L24
        L97:
            java.lang.String r0 = "onBufferingUpdate"
            boolean r0 = r4.equals(r0)
            if (r0 == 0) goto L21
            java.lang.String r2 = "bufferingupdate"
            goto L24
        La2:
            java.lang.String r0 = "onPosterShow"
            boolean r0 = r4.equals(r0)
            if (r0 == 0) goto L21
            java.lang.String r2 = "postershow"
            goto L24
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS1028S0100000_44.invoke$0(kotlin.jvm.internal.ALambdaS1028S0100000_44, java.lang.Object, java.lang.Object, java.lang.Object):java.lang.Object");
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS1028S0100000_44 aLambdaS1028S0100000_44, Object obj, Object obj2, Object obj3) {
        LiveRoomStruct liveRoomStruct;
        Object next;
        List<CoCreatorStruct> list;
        Object obj4;
        LiveRoomStruct liveRoomStruct2;
        String str;
        String uid = (String) obj;
        long jLongValue = ((Number) obj2).longValue();
        boolean zBooleanValue = ((Boolean) obj3).booleanValue();
        Intrinsics.checkNotNullParameter(uid, "uid");
        List<C21618719cM> list2 = ((CoCreatorPanel) aLambdaS1028S0100000_44.l0).LIZIZ;
        ArrayList arrayList = new ArrayList();
        for (Object obj5 : list2) {
            if (((C21618719cM) obj5).LIZ == 0) {
                arrayList.add(obj5);
            }
        }
        Iterator it = arrayList.iterator();
        while (true) {
            liveRoomStruct = null;
            obj4 = null;
            if (it.hasNext()) {
                next = it.next();
                CoCreatorStruct coCreatorStruct = ((C21618719cM) next).LIZJ;
                if (coCreatorStruct != null) {
                    str = coCreatorStruct.uid;
                } else {
                    str = null;
                }
                if (Intrinsics.areEqual(str, uid)) {
                    break;
                }
            } else {
                next = null;
                break;
            }
        }
        C21618719cM c21618719cM = (C21618719cM) next;
        if (c21618719cM != null) {
            CoCreatorPanel coCreatorPanel = (CoCreatorPanel) aLambdaS1028S0100000_44.l0;
            int iIndexOf = coCreatorPanel.LIZIZ.indexOf(c21618719cM);
            List<C21618719cM> mutableList = CollectionsKt___CollectionsKt.toMutableList((Collection) coCreatorPanel.LIZIZ);
            CoCreatorStruct coCreatorStruct2 = c21618719cM.LIZJ;
            if (coCreatorStruct2 != null) {
                LiveRoomStruct liveRoomStruct3 = coCreatorStruct2.liveRoom;
                if (liveRoomStruct3 != null) {
                    if (zBooleanValue) {
                        jLongValue = 0;
                    }
                    liveRoomStruct3.roomId = jLongValue;
                    String str2 = coCreatorPanel.LIZLLL.d;
                    if (str2 == null) {
                        str2 = "";
                    }
                    if (CoCreateFetcherExp.LIZ(str2)) {
                        C21618419cJ.LJIIZILJ(coCreatorPanel.LIZ, uid, liveRoomStruct3.roomId, null, 24);
                    } else {
                        CooperationInfoStruct cooperationInfoStruct = coCreatorPanel.LIZ.cooperationInfo;
                        if (cooperationInfoStruct != null && (list = cooperationInfoStruct.coCreators) != null) {
                            Iterator<T> it2 = list.iterator();
                            while (true) {
                                if (!it2.hasNext()) {
                                    break;
                                }
                                Object next2 = it2.next();
                                if (Intrinsics.areEqual(((CoCreatorStruct) next2).uid, uid)) {
                                    obj4 = next2;
                                    break;
                                }
                            }
                            CoCreatorStruct coCreatorStruct3 = (CoCreatorStruct) obj4;
                            if (coCreatorStruct3 != null && (liveRoomStruct2 = coCreatorStruct3.liveRoom) != null) {
                                liveRoomStruct2.roomId = liveRoomStruct3.roomId;
                            }
                        }
                    }
                    liveRoomStruct = liveRoomStruct3;
                }
                coCreatorStruct2.liveRoom = liveRoomStruct;
            } else {
                coCreatorStruct2 = null;
            }
            mutableList.set(iIndexOf, new C21618719cM(c21618719cM.LIZ, c21618719cM.LIZIZ, coCreatorStruct2, c21618719cM.LIZLLL, c21618719cM.LJ, c21618719cM.LJFF));
            ((LiveStateManagerV2) C786380UmH.LIZIZ()).LJIIJ(C786380UmH.LIZ(coCreatorPanel.LIZ, "co_creator_head"), Long.parseLong(uid));
            coCreatorPanel.LIZIZ = mutableList;
            coCreatorPanel.LJIIJ.notifyItemChanged(iIndexOf);
        }
        return Unit.INSTANCE;
    }
}
