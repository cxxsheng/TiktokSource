package kotlin.jvm.internal;

import X.C0APH;
import X.C0M4N;
import X.C1442240nWd;
import X.C1621630sBy;
import X.C933160aHX;
import X.C933520aI7;
import X.C946130acS;
import X.C946140acT;
import X.C947380aeT;
import X.C948920agx;
import X.C948940agz;
import X.C950140aiv;
import X.C950320ajD;
import X.C950880ak7;
import X.C954320apf;
import X.InterfaceC500160Jch;
import X.InterfaceC947260aeH;
import X.InterfaceC949960aid;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import com.bytedance.android.dynamic.model.HTSLivePaidLiveContainer;
import com.bytedance.android.live.base.model.data.CloudCollaborateMember;
import com.bytedance.android.live.base.model.user.IBaseUser;
import com.bytedance.android.live.base.model.user.NewProfileUser;
import com.bytedance.android.live.base.model.user.ProfilePoiInfo;
import com.bytedance.android.live.base.model.user.User;
import com.bytedance.android.live.core.utils.ToastUtil;
import com.bytedance.android.live.core.utils.UtilityKotlinExtentionsKt;
import com.bytedance.android.livesdk.interactivity.grouplive.CollaborateWidget;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.salamander.endlive.FOLLOW_ANIMATION;
import com.relax.relaxframework.RelaxFrameworkKt;
import com.relax.relaxframework.TapEvent;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.xtab.newtab.middleware.LiveTabFeedChannelRefreshDataMiddlewareKt$LiveTabFeedChannelDataMiddleware$1;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Ref;

/* loaded from: classes16.dex */
public class ALambdaS32S0500000_22 extends Lambda implements Function1 {
    public final int $t;
    public Object l0;
    public Object l1;
    public Object l2;
    public Object l3;
    public Object l4;

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        switch (this.$t) {
            case 0:
                return invoke$0(this, obj);
            case 1:
                return invoke$1(this, obj);
            case 2:
                return invoke$2(this, obj);
            case 3:
                return invoke$3(this, obj);
            case 4:
                return invoke$4(this, obj);
            case 5:
                return invoke$5(this, obj);
            case 6:
                return invoke$6(this, obj);
            default:
                return null;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0070  */
    /* JADX WARN: Type inference failed for: r0v11, types: [T, java.lang.Object] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$0(kotlin.jvm.internal.ALambdaS32S0500000_22 r5, java.lang.Object r6) {
        /*
            X.0aiU r6 = (X.C949870aiU) r6
            java.lang.String r0 = "res"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r6, r0)
            java.lang.Object r1 = r5.l0
            kotlin.jvm.internal.Ref$BooleanRef r1 = (kotlin.jvm.internal.Ref.BooleanRef) r1
            r0 = 0
            r1.element = r0
            java.lang.Class<X.0CYr> r1 = X.C319780CYr.class
            X.0aiT r0 = r6.LIZIZ
            if (r0 == 0) goto L76
            java.lang.String r0 = r0.LIZJ
        L16:
            java.util.Map r3 = X.C950530ajY.LJI(r1, r0)
            java.util.LinkedHashMap r3 = (java.util.LinkedHashMap) r3
            java.lang.String r2 = "data"
            java.lang.Object r0 = r3.get(r2)
            if (r0 == 0) goto L70
            java.lang.String r0 = "status_code"
            java.lang.Object r1 = r3.get(r0)
            java.lang.String r0 = "null cannot be cast to non-null type kotlin.Int"
            kotlin.jvm.internal.Intrinsics.checkNotNull(r1, r0)
            java.lang.Integer r1 = (java.lang.Integer) r1
            int r0 = r1.intValue()
            if (r0 != 0) goto L70
            kotlin.jvm.internal.Ref$ObjectRef r4 = new kotlin.jvm.internal.Ref$ObjectRef
            r4.<init>()
            java.lang.Object r0 = r3.get(r2)
            r4.element = r0
            java.lang.Object r2 = r5.l2
            kotlin.jvm.functions.Function1 r2 = (kotlin.jvm.functions.Function1) r2
            kotlin.jvm.internal.ALambdaS891S0100000_7 r1 = new kotlin.jvm.internal.ALambdaS891S0100000_7
            r0 = 0
            r1.<init>(r4, r0)
            r2.invoke(r1)
            java.lang.Object r3 = r5.l3
            kotlin.jvm.functions.Function1 r3 = (kotlin.jvm.functions.Function1) r3
            kotlin.jvm.internal.ALambdaS480S0200000_7 r2 = new kotlin.jvm.internal.ALambdaS480S0200000_7
            java.lang.Object r1 = r5.l1
            kotlin.jvm.functions.Function1 r1 = (kotlin.jvm.functions.Function1) r1
            r0 = 0
            r2.<init>(r1, r4, r0)
            r3.invoke(r2)
            java.lang.Object r2 = r5.l4
            kotlin.jvm.functions.Function1 r2 = (kotlin.jvm.functions.Function1) r2
            kotlin.jvm.internal.ALambdaS891S0100000_7 r1 = new kotlin.jvm.internal.ALambdaS891S0100000_7
            r0 = 1
            r1.<init>(r4, r0)
            r2.invoke(r1)
        L6d:
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            return r0
        L70:
            java.lang.String r0 = "网络错误，请稍后重试"
            com.bytedance.android.live.core.utils.ToastUtil.centerToast(r0)
            goto L6d
        L76:
            r0 = 0
            goto L16
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS32S0500000_22.invoke$0(kotlin.jvm.internal.ALambdaS32S0500000_22, java.lang.Object):java.lang.Object");
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS32S0500000_22 aLambdaS32S0500000_22, Object obj) {
        String idString;
        ViewGroup viewGroup = ((CollaborateWidget) aLambdaS32S0500000_22.l4).containerView;
        if (viewGroup != null) {
            UtilityKotlinExtentionsKt.LJJIFFI(viewGroup, true);
        }
        Ref.LongRef longRef = (Ref.LongRef) aLambdaS32S0500000_22.l0;
        long j = longRef.element;
        if (j > 1) {
            long j2 = j - 1;
            longRef.element = j2;
            TextView textView = ((CollaborateWidget) aLambdaS32S0500000_22.l4).a;
            if (textView != null) {
                textView.setText(String.valueOf(j2));
            }
        } else {
            CollaborateWidget collaborateWidget = (CollaborateWidget) aLambdaS32S0500000_22.l4;
            long j3 = ((CloudCollaborateMember) aLambdaS32S0500000_22.l2).c;
            Map<String, String> map = (Map) aLambdaS32S0500000_22.l1;
            IBaseUser iBaseUser = ((CloudCollaborateMember) aLambdaS32S0500000_22.l3).b;
            if (iBaseUser != null) {
                idString = iBaseUser.getIdString();
            } else {
                idString = null;
            }
            collaborateWidget.Ig(j3, map, idString, Long.valueOf(((CloudCollaborateMember) aLambdaS32S0500000_22.l3).c), false);
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:11:0x002d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$1(kotlin.jvm.internal.ALambdaS32S0500000_22 r6, java.lang.Object r7) {
        /*
            com.bytedance.android.dynamic.model.HTSLiveLiveDynamicDetailsForAnchorData r7 = (com.bytedance.android.dynamic.model.HTSLiveLiveDynamicDetailsForAnchorData) r7
            java.lang.String r0 = "res"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r7, r0)
            java.lang.Object r2 = r6.l3
            kotlin.jvm.internal.Ref$LongRef r2 = (kotlin.jvm.internal.Ref.LongRef) r2
            com.bytedance.android.dynamic.model.HTSLivePaidLiveContainer r0 = r7.getPaidLive()
            if (r0 == 0) goto Lbc
            java.lang.Long r0 = r0.getMaxTime()
            if (r0 == 0) goto Lbc
            long r0 = r0.longValue()
        L1b:
            r2.element = r0
            java.lang.Object r1 = r6.l0
            kotlin.jvm.internal.Ref$ObjectRef r1 = (kotlin.jvm.internal.Ref.ObjectRef) r1
            com.bytedance.android.dynamic.model.HTSLivePaidLiveContainer r0 = r7.getPaidLive()
            if (r0 == 0) goto L2d
            java.lang.String r0 = r0.getLastTicketId()
            if (r0 != 0) goto L33
        L2d:
            java.lang.Object r0 = r6.l0
            kotlin.jvm.internal.Ref$ObjectRef r0 = (kotlin.jvm.internal.Ref.ObjectRef) r0
            T r0 = r0.element
        L33:
            r1.element = r0
            java.lang.Object r0 = r6.l1
            kotlin.jvm.functions.Function0 r0 = (kotlin.jvm.functions.Function0) r0
            java.lang.Object r0 = r0.invoke()
            r3 = 0
            if (r0 == 0) goto Lb1
            java.lang.Object r4 = X.C950530ajY.LIZJ(r0)
            com.bytedance.android.dynamic.model.HTSLivePaidLiveContainer r4 = (com.bytedance.android.dynamic.model.HTSLivePaidLiveContainer) r4
            if (r4 == 0) goto Lb1
            com.bytedance.android.dynamic.model.HTSLivePaidLiveContainer r0 = r7.getPaidLive()
            r5 = 0
            if (r0 == 0) goto Lba
            java.lang.Boolean r1 = r0.getHasMore()
        L53:
            java.lang.String r0 = "null cannot be cast to non-null type kotlin.Any"
            kotlin.jvm.internal.Intrinsics.checkNotNull(r1, r0)
            r4.setHasMore(r1)
            java.lang.Object r0 = r6.l1
            kotlin.jvm.functions.Function0 r0 = (kotlin.jvm.functions.Function0) r0
            java.lang.Object r0 = r0.invoke()
            com.bytedance.android.dynamic.model.HTSLivePaidLiveContainer r0 = (com.bytedance.android.dynamic.model.HTSLivePaidLiveContainer) r0
            if (r0 == 0) goto L88
            java.util.ArrayList r2 = r0.getPaidLive()
            if (r2 == 0) goto L88
            r0 = 1
            java.util.ArrayList[] r1 = new java.util.ArrayList[r0]
            com.bytedance.android.dynamic.model.HTSLivePaidLiveContainer r0 = r7.getPaidLive()
            if (r0 == 0) goto L7c
            java.util.ArrayList r0 = r0.getPaidLive()
            if (r0 != 0) goto L82
        L7c:
            X.0agZ[] r0 = new X.C948680agZ[r3]
            java.util.ArrayList r0 = X.C948920agx.LJIIJJI(r0)
        L82:
            r1[r3] = r0
            java.util.ArrayList r5 = X.C948920agx.LIZIZ(r2, r1)
        L88:
            r4.setPaidLive(r5)
            java.lang.Object r0 = r6.l0
            kotlin.jvm.internal.Ref$ObjectRef r0 = (kotlin.jvm.internal.Ref.ObjectRef) r0
            T r0 = r0.element
            java.lang.String r0 = (java.lang.String) r0
            r4.setLastTicketId(r0)
            java.lang.Object r0 = r6.l3
            kotlin.jvm.internal.Ref$LongRef r0 = (kotlin.jvm.internal.Ref.LongRef) r0
            long r0 = r0.element
            java.lang.Long r0 = java.lang.Long.valueOf(r0)
            r4.setMaxTime(r0)
            java.lang.Object r2 = r6.l4
            kotlin.jvm.functions.Function1 r2 = (kotlin.jvm.functions.Function1) r2
            kotlin.jvm.internal.ALambdaS906S0100000_22 r1 = new kotlin.jvm.internal.ALambdaS906S0100000_22
            r0 = 32
            r1.<init>(r4, r0)
            r2.invoke(r1)
        Lb1:
            java.lang.Object r0 = r6.l2
            kotlin.jvm.internal.Ref$BooleanRef r0 = (kotlin.jvm.internal.Ref.BooleanRef) r0
            r0.element = r3
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            return r0
        Lba:
            r1 = r5
            goto L53
        Lbc:
            java.lang.Object r0 = r6.l3
            kotlin.jvm.internal.Ref$LongRef r0 = (kotlin.jvm.internal.Ref.LongRef) r0
            long r0 = r0.element
            goto L1b
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS32S0500000_22.invoke$1(kotlin.jvm.internal.ALambdaS32S0500000_22, java.lang.Object):java.lang.Object");
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS32S0500000_22 aLambdaS32S0500000_22, Object obj) {
        C946130acS c946130acS;
        ToastUtil.centerToast(R.string.__res_0x7f119177);
        C954320apf c954320apf = (C954320apf) aLambdaS32S0500000_22.l4;
        C1442240nWd poiInfo = (C1442240nWd) aLambdaS32S0500000_22.l1;
        View view = (View) aLambdaS32S0500000_22.l3;
        NewProfileUser user = (NewProfileUser) aLambdaS32S0500000_22.l2;
        C946140acT data = (C946140acT) aLambdaS32S0500000_22.l0;
        c954320apf.getClass();
        Intrinsics.checkNotNullParameter(poiInfo, "poiInfo");
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(user, "user");
        Intrinsics.checkNotNullParameter(data, "data");
        if (poiInfo.LIZ && poiInfo.LIZJ.length() > 0) {
            String strLJJIII = C1621630sBy.LJJIII(R.string.__res_0x7f1191a5);
            StringBuilder sb = StringBuilderCache.get();
            sb.append(strLJJIII);
            sb.append(user.baseProfileInfo.poiInfo.getCity());
            sb.append(" | ");
            sb.append(poiInfo.LIZIZ);
            data.LIZIZ = StringBuilderCache.release(sb);
            ProfilePoiInfo profilePoiInfo = user.baseProfileInfo.poiInfo;
            if (profilePoiInfo != null) {
                profilePoiInfo.setPoiId(Long.parseLong(poiInfo.LIZJ));
                profilePoiInfo.setPoiIdStr(poiInfo.LIZJ);
                profilePoiInfo.setContent(data.LIZIZ);
            }
            if ((view instanceof C946130acS) && (c946130acS = (C946130acS) view) != null) {
                c946130acS.LIZIZ(data, user);
            }
        } else {
            ProfilePoiInfo profilePoiInfo2 = user.baseProfileInfo.poiInfo;
            if (profilePoiInfo2 != null) {
                profilePoiInfo2.setPoiId(0L);
                profilePoiInfo2.setPoiIdStr("");
                profilePoiInfo2.setContent("");
            }
            view.setVisibility(8);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$4(ALambdaS32S0500000_22 aLambdaS32S0500000_22, Object obj) {
        InterfaceC947260aeH interfaceC947260aeH;
        String idStr;
        TapEvent e = (TapEvent) obj;
        Intrinsics.checkNotNullParameter(e, "e");
        if (!((C947380aeT) aLambdaS32S0500000_22.l2).LIZ.getUserInfo().isLogin()) {
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            linkedHashMap.put("enter_from", "live_detail");
            linkedHashMap.put("source", "live");
            linkedHashMap.put("action_type", "follow");
            linkedHashMap.put("from_type", -1);
            Map mapMutableMapOf = MapsKt__MapsKt.mutableMapOf(TuplesKt.to("context", linkedHashMap));
            Intrinsics.checkNotNull(mapMutableMapOf, "null cannot be cast to non-null type kotlin.collections.MutableMap<kotlin.String, kotlin.Any>");
            Map mapAsMutableMap = TypeIntrinsics.asMutableMap(mapMutableMapOf);
            C950140aiv.LJ(mapAsMutableMap);
            C950320ajD.LIZ(mapAsMutableMap, new ALambdaS492S0200000_19((Ref.ObjectRef) aLambdaS32S0500000_22.l1, (Ref.ObjectRef<Function1<TapEvent, Unit>>) e, (TapEvent) 10), ((C947380aeT) aLambdaS32S0500000_22.l2).LJII);
        } else {
            C947380aeT c947380aeT = (C947380aeT) aLambdaS32S0500000_22.l2;
            if (c947380aeT.LJFF != null && (interfaceC947260aeH = c947380aeT.LJ) != null) {
                User userInvoke = c947380aeT.LIZJ.invoke();
                if (userInvoke == null || (idStr = userInvoke.getIdStr()) == null) {
                    idStr = "0";
                }
                Room room = ((C947380aeT) aLambdaS32S0500000_22.l2).LJFF;
                Intrinsics.checkNotNull(room);
                interfaceC947260aeH.LJIJ(idStr, room, new ALambdaS90S0400000_12((Function1) aLambdaS32S0500000_22.l3, (Function1<? super Function1<? super Boolean, Boolean>, Unit>) aLambdaS32S0500000_22.l4, (Function1<? super Function1<? super FOLLOW_ANIMATION, ? extends FOLLOW_ANIMATION>, Unit>) aLambdaS32S0500000_22.l0, (Ref.ObjectRef<InterfaceC500160Jch>) aLambdaS32S0500000_22.l2, (C947380aeT) 0), new ALambdaS906S0100000_22((C947380aeT) aLambdaS32S0500000_22.l2, 296));
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$5(ALambdaS32S0500000_22 aLambdaS32S0500000_22, Object obj) {
        ArrayList itemSizes = (ArrayList) obj;
        Intrinsics.checkNotNullParameter(itemSizes, "itemSizes");
        T t2 = ((Ref.ObjectRef) aLambdaS32S0500000_22.l2).element;
        boolean z = false;
        if (t2 == 0) {
            C950880ak7.LIZ("setItemSize: previousItemsRange is nil");
        } else {
            Intrinsics.checkNotNull(t2);
            int i = ((C948940agz) t2).LIZJ;
            T t3 = ((Ref.ObjectRef) aLambdaS32S0500000_22.l2).element;
            Intrinsics.checkNotNull(t3);
            int i2 = i - ((C948940agz) t3).LIZIZ;
            IntCompanionObject intCompanionObject = IntCompanionObject.INSTANCE;
            int size = itemSizes.size();
            Intrinsics.checkNotNullParameter(intCompanionObject, "<this>");
            if (i2 != size) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("setItemSize: itemSizes length ");
                sb.append(itemSizes.size());
                sb.append(" is not equal to filtered items length ");
                T t4 = ((Ref.ObjectRef) aLambdaS32S0500000_22.l2).element;
                Intrinsics.checkNotNull(t4);
                int i3 = ((C948940agz) t4).LIZJ;
                T t5 = ((Ref.ObjectRef) aLambdaS32S0500000_22.l2).element;
                Intrinsics.checkNotNull(t5);
                sb.append(i3 - ((C948940agz) t5).LIZIZ);
                C950880ak7.LIZ(StringBuilderCache.release(sb));
            } else {
                T t6 = ((Ref.ObjectRef) aLambdaS32S0500000_22.l2).element;
                Intrinsics.checkNotNull(t6);
                int i4 = ((C948940agz) t6).LIZIZ;
                int iLJ = C948920agx.LJ((ArrayList) ((Ref.ObjectRef) aLambdaS32S0500000_22.l1).element);
                int size2 = itemSizes.size() + i4;
                InterfaceC949960aid interfaceC949960aid = RelaxFrameworkKt.LIZ;
                if (iLJ >= size2) {
                    iLJ = size2;
                }
                Ref.ObjectRef objectRef = (Ref.ObjectRef) aLambdaS32S0500000_22.l1;
                Ref.IntRef intRef = (Ref.IntRef) aLambdaS32S0500000_22.l0;
                int i5 = i4;
                while (i5 < iLJ) {
                    Object obj2 = itemSizes.get(i5 - i4);
                    Intrinsics.checkNotNull(obj2, "null cannot be cast to non-null type kotlin.Int");
                    int iIntValue = ((Integer) obj2).intValue();
                    Object obj3 = ((ArrayList) objectRef.element).get(i5);
                    Intrinsics.checkNotNull(obj3, "null cannot be cast to non-null type kotlin.Int");
                    int iIntValue2 = iIntValue - ((Integer) obj3).intValue();
                    if (iIntValue2 == 0) {
                        i5++;
                    } else {
                        intRef.element += iIntValue2;
                        ((ArrayList) objectRef.element).set(i5, Integer.valueOf(iIntValue));
                        i5++;
                        z = true;
                    }
                }
                if (z) {
                    ((Function1) aLambdaS32S0500000_22.l3).invoke(AFLambdaS353S0000000_1.get$arr$(54));
                    ((Function1) aLambdaS32S0500000_22.l4).invoke(AFLambdaS353S0000000_1.get$arr$(55));
                }
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:111:0x0257  */
    /* JADX WARN: Removed duplicated region for block: B:121:0x0280  */
    /* JADX WARN: Removed duplicated region for block: B:131:0x02c6  */
    /* JADX WARN: Removed duplicated region for block: B:133:0x02d3  */
    /* JADX WARN: Removed duplicated region for block: B:134:0x02d6  */
    /* JADX WARN: Removed duplicated region for block: B:135:0x02d9  */
    /* JADX WARN: Removed duplicated region for block: B:136:0x02db  */
    /* JADX WARN: Removed duplicated region for block: B:137:0x02df  */
    /* JADX WARN: Removed duplicated region for block: B:138:0x02e2  */
    /* JADX WARN: Removed duplicated region for block: B:142:0x02eb A[PHI: r9
      0x02eb: PHI (r9v15 java.util.List<com.bytedance.android.live.base.model.feed.FeedItem>) = 
      (r9v14 java.util.List<com.bytedance.android.live.base.model.feed.FeedItem>)
      (r9v24 java.util.List<com.bytedance.android.live.base.model.feed.FeedItem>)
      (r9v24 java.util.List<com.bytedance.android.live.base.model.feed.FeedItem>)
      (r9v24 java.util.List<com.bytedance.android.live.base.model.feed.FeedItem>)
     binds: [B:140:0x02e7, B:89:0x01eb, B:91:0x01f1, B:93:0x01f7] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:189:0x03d6  */
    /* JADX WARN: Removed duplicated region for block: B:199:0x03ff  */
    /* JADX WARN: Removed duplicated region for block: B:209:0x0445  */
    /* JADX WARN: Removed duplicated region for block: B:211:0x0451  */
    /* JADX WARN: Removed duplicated region for block: B:212:0x0454  */
    /* JADX WARN: Removed duplicated region for block: B:213:0x0456  */
    /* JADX WARN: Removed duplicated region for block: B:214:0x0459  */
    /* JADX WARN: Removed duplicated region for block: B:215:0x045b  */
    /* JADX WARN: Removed duplicated region for block: B:216:0x045f  */
    /* JADX WARN: Removed duplicated region for block: B:217:0x0462  */
    /* JADX WARN: Removed duplicated region for block: B:221:0x046b A[PHI: r10
      0x046b: PHI (r10v2 java.util.List<com.bytedance.android.live.base.model.feed.FeedItem>) = 
      (r10v1 java.util.List<com.bytedance.android.live.base.model.feed.FeedItem>)
      (r10v8 java.util.List<com.bytedance.android.live.base.model.feed.FeedItem>)
      (r10v8 java.util.List<com.bytedance.android.live.base.model.feed.FeedItem>)
      (r10v8 java.util.List<com.bytedance.android.live.base.model.feed.FeedItem>)
     binds: [B:219:0x0467, B:167:0x036c, B:169:0x0372, B:171:0x0378] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:240:0x04b1  */
    /* JADX WARN: Removed duplicated region for block: B:251:0x04d6  */
    /* JADX WARN: Removed duplicated region for block: B:262:0x04fa  */
    /* JADX WARN: Removed duplicated region for block: B:265:0x0500  */
    /* JADX WARN: Removed duplicated region for block: B:269:0x0514  */
    /* JADX WARN: Removed duplicated region for block: B:273:0x051e  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x007f  */
    /* JADX WARN: Removed duplicated region for block: B:312:0x05ca A[PHI: r7
      0x05ca: PHI (r7v6 java.lang.Integer) = (r7v5 java.lang.Integer), (r7v10 java.lang.Integer), (r7v10 java.lang.Integer), (r7v10 java.lang.Integer) binds: [B:310:0x05c7, B:293:0x057a, B:295:0x0580, B:297:0x0586] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:315:0x05ce A[PHI: r7 r8
      0x05ce: PHI (r7v7 java.lang.Integer) = (r7v6 java.lang.Integer), (r7v9 java.lang.Integer), (r7v9 java.lang.Integer), (r7v9 java.lang.Integer) binds: [B:313:0x05cb, B:300:0x059a, B:302:0x05a0, B:304:0x05a6] A[DONT_GENERATE, DONT_INLINE]
      0x05ce: PHI (r8v7 java.lang.Integer) = (r8v6 java.lang.Integer), (r8v9 java.lang.Integer), (r8v9 java.lang.Integer), (r8v9 java.lang.Integer) binds: [B:313:0x05cb, B:300:0x059a, B:302:0x05a0, B:304:0x05a6] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:317:0x05d3  */
    /* JADX WARN: Removed duplicated region for block: B:318:0x05d6  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x00d9  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x00df  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x0150  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x0156  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$6(kotlin.jvm.internal.ALambdaS32S0500000_22 r33, java.lang.Object r34) {
        /*
            Method dump skipped, instructions count: 1501
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS32S0500000_22.invoke$6(kotlin.jvm.internal.ALambdaS32S0500000_22, java.lang.Object):java.lang.Object");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS32S0500000_22(CollaborateWidget collaborateWidget, CollaborateWidget collaborateWidget2, Ref.LongRef longRef, CloudCollaborateMember cloudCollaborateMember, Map<String, String> map, CloudCollaborateMember cloudCollaborateMember2) {
        super(1);
        this.$t = cloudCollaborateMember2;
        this.l4 = collaborateWidget;
        this.l0 = collaborateWidget2;
        this.l2 = longRef;
        this.l1 = cloudCollaborateMember;
        this.l3 = map;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS32S0500000_22(C947380aeT c947380aeT, C947380aeT c947380aeT2, Ref.ObjectRef<Function1<TapEvent, Unit>> objectRef, Function1<? super Function1<? super Boolean, Boolean>, Unit> function1, Function1<? super Function1<? super FOLLOW_ANIMATION, ? extends FOLLOW_ANIMATION>, Unit> function12, Ref.ObjectRef<InterfaceC500160Jch> objectRef2) {
        super(1);
        this.$t = objectRef2;
        this.l2 = c947380aeT;
        this.l1 = c947380aeT2;
        this.l3 = objectRef;
        this.l4 = function1;
        this.l0 = function12;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS32S0500000_22(Ref.BooleanRef booleanRef, Ref.BooleanRef booleanRef2, Function1<? super Function1<? super Boolean, Boolean>, Unit> function1, Function1<? super Function1<? super String, String>, Unit> function12, Function1<? super Function1<? super String, String>, Unit> function13, Function1<? super String, String> function14) {
        super(1);
        this.$t = function14;
        this.l0 = booleanRef;
        this.l2 = booleanRef2;
        this.l3 = function1;
        this.l4 = function12;
        this.l1 = function13;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS32S0500000_22(Ref.ObjectRef objectRef, Ref.ObjectRef<C948940agz<Object>> objectRef2, Ref.ObjectRef<ArrayList<Integer>> objectRef3, Function1<? super Function1<? super Integer, Integer>, Unit> function1, Function1<? super Function1<? super Integer, Integer>, Unit> function12, Ref.IntRef intRef) {
        super(1);
        this.$t = intRef;
        this.l2 = objectRef;
        this.l1 = objectRef2;
        this.l3 = objectRef3;
        this.l4 = function1;
        this.l0 = function12;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS32S0500000_22(Ref.LongRef longRef, Ref.LongRef longRef2, Ref.ObjectRef<String> objectRef, Function0<HTSLivePaidLiveContainer> function0, Function1<? super Function1<? super HTSLivePaidLiveContainer, HTSLivePaidLiveContainer>, Unit> function1, Ref.BooleanRef booleanRef) {
        super(1);
        this.$t = booleanRef;
        this.l3 = longRef;
        this.l0 = longRef2;
        this.l1 = objectRef;
        this.l4 = function0;
        this.l2 = function1;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS32S0500000_22(C954320apf c954320apf, C1442240nWd c1442240nWd, View view, NewProfileUser newProfileUser, C946140acT c946140acT, int i) {
        super(1);
        this.$t = i;
        this.l4 = c954320apf;
        this.l1 = c1442240nWd;
        this.l3 = view;
        this.l2 = newProfileUser;
        this.l0 = c946140acT;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS32S0500000_22(C933520aI7 c933520aI7, LiveTabFeedChannelRefreshDataMiddlewareKt$LiveTabFeedChannelDataMiddleware$1 liveTabFeedChannelRefreshDataMiddlewareKt$LiveTabFeedChannelDataMiddleware$1, C0APH c0aph, C0M4N c0m4n, C933160aHX c933160aHX, int i) {
        super(1);
        this.$t = i;
        this.l0 = c933520aI7;
        this.l4 = liveTabFeedChannelRefreshDataMiddlewareKt$LiveTabFeedChannelDataMiddleware$1;
        this.l1 = c0aph;
        this.l3 = c0m4n;
        this.l2 = c933160aHX;
    }
}
