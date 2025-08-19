package kotlin.jvm.internal;

import X.AbstractC375870Ehi;
import X.C0EYV;
import X.C0F5S;
import X.C0FD4;
import X.C0FI9;
import X.C0FIK;
import X.C0FOV;
import X.C375880Ehj;
import X.C384900EwH;
import X.C387540F1h;
import X.C397990FcI;
import X.InterfaceC384830EwA;
import X.InterfaceC385180Ewj;
import X.InterfaceC385220Ewn;
import X.InterfaceC385770Exg;
import android.graphics.Typeface;
import android.text.Spannable;
import android.text.TextPaint;
import android.text.style.MetricAffectingSpan;
import android.view.View;
import com.bytedance.im.core.model.IMError;
import com.bytedance.kmp.live.bean.LabelInfo;
import com.bytedance.kmp.live.bean.Room;
import com.bytedance.kmp.live.bean.SpliceLabel;
import com.bytedance.kmp.live.bean.User;
import com.bytedance.kmp.live.bean.feed.FeedItem;
import com.bytedance.kmp.live.commonui.feed.DuxListFooterLayoutKt;
import com.bytedance.kmp.live.commonui.feed.DuxListFooterStatusEnum;
import com.bytedance.kmp.live.commonui.feed.FlexListFooterStatusInfo;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.im.business.group.adapter.FakeSearchMoreAiIMContact;
import com.ss.android.ugc.aweme.im.business.group.adapter.NewAtMemberAdapterHorizontal;
import com.ss.android.ugc.aweme.im.sdk.group.GroupMemberAddFragment;
import com.ss.android.ugc.aweme.im.sdk.relations.adapter.SearchHeadListAdapter;
import com.ss.android.ugc.aweme.im.service.model.IMContact;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import com.ss.android.ugc.aweme.im.service.utils.IMLog2;
import com.ss.android.ugc.aweme.im.service.utils.IMModuleTag;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.functions.Function4;

/* loaded from: classes54.dex */
public class ALambdaS630S0200000_8 extends Lambda implements Function3 {
    public final int $t;
    public Object l0;
    public Object l1;

    @Override // kotlin.jvm.functions.Function3
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
        switch (this.$t) {
            case 0:
                return invoke$0(this, obj, obj2, obj3);
            case 1:
                return invoke$1(this, obj, obj2, obj3);
            case 2:
                return invoke$2(this, obj, obj2, obj3);
            case 3:
                return invoke$3(this, obj, obj2, obj3);
            case 4:
                return invoke$4(this, obj, obj2, obj3);
            case 5:
                return invoke$5(this, obj, obj2, obj3);
            case 6:
                return invoke$6(this, obj, obj2, obj3);
            case 7:
                return invoke$7(this, obj, obj2, obj3);
            case 8:
                return invoke$8(this, obj, obj2, obj3);
            default:
                return null;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS630S0200000_8(InterfaceC385180Ewj interfaceC385180Ewj, C0EYV c0eyv, int i) {
        super(3);
        this.$t = i;
        this.l0 = interfaceC385180Ewj;
        this.l1 = c0eyv;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS630S0200000_8(InterfaceC384830EwA interfaceC384830EwA, FeedItem feedItem, int i) {
        super(3);
        this.$t = i;
        this.l0 = interfaceC384830EwA;
        this.l1 = feedItem;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS630S0200000_8(DuxListFooterStatusEnum duxListFooterStatusEnum, FlexListFooterStatusInfo flexListFooterStatusInfo, int i) {
        super(3);
        this.$t = i;
        this.l0 = duxListFooterStatusEnum;
        this.l1 = flexListFooterStatusInfo;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS630S0200000_8(NewAtMemberAdapterHorizontal newAtMemberAdapterHorizontal, AbstractC375870Ehi abstractC375870Ehi, int i) {
        super(3);
        this.$t = i;
        this.l1 = newAtMemberAdapterHorizontal;
        this.l0 = abstractC375870Ehi;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS630S0200000_8(Spannable spannable, Spannable spannable2, Function4<? super C0FOV, ? super C387540F1h, ? super C0FD4, ? super C0FIK, ? extends Typeface> function4) {
        super(3);
        this.$t = function4;
        this.l1 = spannable;
        this.l0 = spannable2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS630S0200000_8(C397990FcI c397990FcI, C397990FcI c397990FcI2, Function1<? super IMContact, Unit> function1) {
        super(3);
        this.$t = function1;
        this.l1 = c397990FcI;
        this.l0 = c397990FcI2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS630S0200000_8(GroupMemberAddFragment groupMemberAddFragment, GroupMemberAddFragment groupMemberAddFragment2, List<String> list) {
        super(3);
        this.$t = list;
        this.l1 = groupMemberAddFragment;
        this.l0 = groupMemberAddFragment2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS630S0200000_8(SearchHeadListAdapter searchHeadListAdapter, SearchHeadListAdapter searchHeadListAdapter2, Function1<? super IMContact, Unit> function1) {
        super(3);
        this.$t = function1;
        this.l1 = searchHeadListAdapter;
        this.l0 = searchHeadListAdapter2;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS630S0200000_8 aLambdaS630S0200000_8, Object obj, Object obj2, Object obj3) {
        InterfaceC385220Ewn item = (InterfaceC385220Ewn) obj;
        C0F5S c0f5s = (C0F5S) obj2;
        int iIntValue = ((Number) obj3).intValue();
        Intrinsics.checkNotNullParameter(item, "$this$item");
        if ((iIntValue & 17) == 16 && c0f5s.LJIIZILJ()) {
            c0f5s.LJIJ();
        } else {
            DuxListFooterLayoutKt.LIZLLL((DuxListFooterStatusEnum) aLambdaS630S0200000_8.l0, (FlexListFooterStatusInfo) aLambdaS630S0200000_8.l1, null, c0f5s, 0, 4);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS630S0200000_8 aLambdaS630S0200000_8, Object obj, Object obj2, Object obj3) {
        InterfaceC385770Exg item = (InterfaceC385770Exg) obj;
        C0F5S c0f5s = (C0F5S) obj2;
        int iIntValue = ((Number) obj3).intValue();
        Intrinsics.checkNotNullParameter(item, "$this$item");
        if ((iIntValue & 17) == 16 && c0f5s.LJIIZILJ()) {
            c0f5s.LJIJ();
        } else {
            DuxListFooterLayoutKt.LIZLLL((DuxListFooterStatusEnum) aLambdaS630S0200000_8.l0, (FlexListFooterStatusInfo) aLambdaS630S0200000_8.l1, null, c0f5s, 0, 4);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$7(ALambdaS630S0200000_8 aLambdaS630S0200000_8, Object obj, Object obj2, Object obj3) {
        IMContact item;
        Function1 function1;
        int iIntValue = ((Number) obj).intValue();
        int iIntValue2 = ((Number) obj2).intValue();
        View view = (View) obj3;
        Intrinsics.checkNotNullParameter(view, "view");
        if (iIntValue == 2 && (item = ((SearchHeadListAdapter) aLambdaS630S0200000_8.l1).getItem(iIntValue2)) != null && (function1 = (Function1) aLambdaS630S0200000_8.l0) != null) {
            function1.invoke(item);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$8(ALambdaS630S0200000_8 aLambdaS630S0200000_8, Object obj, Object obj2, Object obj3) {
        IMContact item;
        Function1 function1;
        int iIntValue = ((Number) obj).intValue();
        int iIntValue2 = ((Number) obj2).intValue();
        View view = (View) obj3;
        Intrinsics.checkNotNullParameter(view, "view");
        if (iIntValue == 1 && (item = ((C397990FcI) aLambdaS630S0200000_8.l1).getItem(iIntValue2)) != null && (function1 = (Function1) aLambdaS630S0200000_8.l0) != null) {
            function1.invoke(item);
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:9:0x0038  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$0(kotlin.jvm.internal.ALambdaS630S0200000_8 r2, java.lang.Object r3, java.lang.Object r4, java.lang.Object r5) {
        /*
            X.0Ezy r3 = (X.InterfaceC387190Ezy) r3
            X.0F5S r4 = (X.C0F5S) r4
            java.lang.Number r5 = (java.lang.Number) r5
            r5.intValue()
            r0 = -353972293(0xffffffffeae6cfbb, float:-1.3951696E26)
            r4.LJIILJJIL(r0)
            java.lang.Object r1 = r2.l0
            X.0Ewj r1 = (X.InterfaceC385180Ewj) r1
            if (r1 != 0) goto L17
            X.0EzV r1 = new X.InterfaceC385180Ewj() { // from class: X.0EzV
                static {
                    /*
                        X.0EzV r0 = new X.0EzV
                        r0.<init>()
                        
                        // error: 0x0005: SPUT (r0 I:X.0EzV) X.0EzV.LIZ X.0EzV
                        return
                    */
                    throw new UnsupportedOperationException("Method not decompiled: X.C386900EzV.<clinit>():void");
                }

                {
                    /*
                        r0 = this;
                        r0.<init>()
                        return
                    */
                    throw new UnsupportedOperationException("Method not decompiled: X.C386900EzV.<init>():void");
                }

                @Override // X.InterfaceC385180Ewj
                public final X.InterfaceC386920EzX LIZ(X.C0EYV r2, X.C0F5S r3) {
                    /*
                        r1 = this;
                        r0 = 285654452(0x1106bdb4, float:1.0629193E-28)
                        r3.LJIILJJIL(r0)
                        X.0EzW r0 = new X.InterfaceC386920EzX() { // from class: X.0EzW
                            static {
                                /*
                                    X.0EzW r0 = new X.0EzW
                                    r0.<init>()
                                    
                                    // error: 0x0005: SPUT (r0 I:X.0EzW) X.0EzW.a X.0EzW
                                    return
                                */
                                throw new UnsupportedOperationException("Method not decompiled: X.C386910EzW.<clinit>():void");
                            }

                            {
                                /*
                                    r0 = this;
                                    r0.<init>()
                                    return
                                */
                                throw new UnsupportedOperationException("Method not decompiled: X.C386910EzW.<init>():void");
                            }

                            @Override // X.InterfaceC386920EzX
                            public final void LIZ(X.InterfaceC370990EZq r1) {
                                /*
                                    r0 = this;
                                    r1.LJJJJIZL()
                                    return
                                */
                                throw new UnsupportedOperationException("Method not decompiled: X.C386910EzW.LIZ(X.0EZq):void");
                            }
                        }
                        r3.LJJIJIIJI()
                        return r0
                    */
                    throw new UnsupportedOperationException("Method not decompiled: X.C386900EzV.LIZ(X.0EYV, X.0F5S):X.0EzX");
                }
            }
        L17:
            java.lang.Object r0 = r2.l1
            X.0EYV r0 = (X.C0EYV) r0
            X.0EzX r2 = r1.LIZ(r0, r4)
            r0 = 1157296644(0x44faf204, float:2007.563)
            r4.LJIILJJIL(r0)
            boolean r0 = r4.LJIIJJI(r2)
            java.lang.Object r1 = r4.LJII()
            if (r0 != 0) goto L38
            X.0F5X r0 = X.C0F5S.LIZ
            r0.getClass()
            X.0F5Y r0 = X.C0F5X.LIZIZ
            if (r1 != r0) goto L40
        L38:
            X.0Ezj r1 = new X.0Ezj
            r1.<init>(r2)
            r4.LJIILIIL(r1)
        L40:
            r4.LJJIJIIJI()
            X.0Ezj r1 = (X.C387040Ezj) r1
            r4.LJJIJIIJI()
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS630S0200000_8.invoke$0(kotlin.jvm.internal.ALambdaS630S0200000_8, java.lang.Object, java.lang.Object, java.lang.Object):java.lang.Object");
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS630S0200000_8 aLambdaS630S0200000_8, Object obj, Object obj2, Object obj3) {
        int i;
        int i2;
        C0FI9 c0fi9 = (C0FI9) obj;
        int iIntValue = ((Number) obj2).intValue();
        int iIntValue2 = ((Number) obj3).intValue();
        Spannable spannable = (Spannable) aLambdaS630S0200000_8.l1;
        Function4 function4 = (Function4) aLambdaS630S0200000_8.l0;
        C0FOV c0fov = c0fi9.LJFF;
        C387540F1h c387540F1h = c0fi9.LIZJ;
        if (c387540F1h == null) {
            C387540F1h c387540F1h2 = C387540F1h.b;
            c387540F1h = C387540F1h.h;
        }
        C0FD4 c0fd4 = c0fi9.LIZLLL;
        if (c0fd4 != null) {
            i = c0fd4.LIZ;
        } else {
            i = 0;
        }
        C0FD4 c0fd42 = new C0FD4(i);
        C0FIK c0fik = c0fi9.LJ;
        if (c0fik != null) {
            i2 = c0fik.LIZ;
        } else {
            i2 = 1;
        }
        final Typeface typeface = (Typeface) function4.invoke(c0fov, c387540F1h, c0fd42, new C0FIK(i2));
        spannable.setSpan(new MetricAffectingSpan(typeface) { // from class: X.0FIs
            public final Typeface a;

            {
                this.a = typeface;
            }

            @Override // android.text.style.CharacterStyle
            public final void updateDrawState(TextPaint textPaint) {
                textPaint.setTypeface(this.a);
            }

            @Override // android.text.style.MetricAffectingSpan
            public final void updateMeasureState(TextPaint textPaint) {
                textPaint.setTypeface(this.a);
            }
        }, iIntValue, iIntValue2, 33);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$4(ALambdaS630S0200000_8 aLambdaS630S0200000_8, Object obj, Object obj2, Object obj3) {
        Long lValueOf;
        String str;
        SpliceLabel spliceLabel;
        Function3<Room, Integer, Map<String, ? extends Object>, Unit> function3LJI;
        Room liveRoom = (Room) obj;
        int iIntValue = ((Number) obj2).intValue();
        Map<String, ? extends Object> paramMap = (Map) obj3;
        Intrinsics.checkNotNullParameter(liveRoom, "liveRoom");
        Intrinsics.checkNotNullParameter(paramMap, "paramMap");
        InterfaceC384830EwA interfaceC384830EwA = (InterfaceC384830EwA) aLambdaS630S0200000_8.l0;
        if (interfaceC384830EwA != null && (function3LJI = interfaceC384830EwA.LJI()) != null) {
            function3LJI.invoke(liveRoom, Integer.valueOf(iIntValue), paramMap);
        }
        InterfaceC384830EwA interfaceC384830EwA2 = (InterfaceC384830EwA) aLambdaS630S0200000_8.l0;
        if (interfaceC384830EwA2 != null) {
            long j = liveRoom.LIZ;
            User user = liveRoom.LJII;
            if (user != null) {
                lValueOf = Long.valueOf(user.LIZ);
            } else {
                lValueOf = null;
            }
            String strValueOf = String.valueOf(lValueOf);
            FeedItem feedItem = (FeedItem) aLambdaS630S0200000_8.l1;
            String str2 = feedItem.LIZIZ;
            LabelInfo labelInfo = liveRoom.LJIIIZ;
            if (labelInfo == null || (spliceLabel = labelInfo.LIZIZ) == null || (str = spliceLabel.LIZ) == null) {
                str = "";
            }
            interfaceC384830EwA2.LJFF(new C384900EwH(j, strValueOf, str2, str, "banner", feedItem.LJ));
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$5(ALambdaS630S0200000_8 aLambdaS630S0200000_8, Object obj, Object obj2, Object obj3) {
        int iIntValue = ((Number) obj).intValue();
        int iIntValue2 = ((Number) obj2).intValue();
        View view = (View) obj3;
        Intrinsics.checkNotNullParameter(view, "view");
        if (iIntValue == 0 || iIntValue == 1 || iIntValue == 2) {
            IMContact item = ((NewAtMemberAdapterHorizontal) aLambdaS630S0200000_8.l1).getItem(iIntValue2);
            if (item instanceof FakeSearchMoreAiIMContact) {
                int i = C375880Ehj.LIZ[((FakeSearchMoreAiIMContact) item).getAtType().ordinal()];
                if (i != 1) {
                    if (i != 2) {
                        IMLog2.LIZJ(IMModuleTag.GROUP_AI, "NewAtMemberAdapterHorizontal click illegal ai type");
                    } else {
                        AbstractC375870Ehi abstractC375870Ehi = (AbstractC375870Ehi) aLambdaS630S0200000_8.l0;
                        if (abstractC375870Ehi != null) {
                            abstractC375870Ehi.zl1();
                        }
                    }
                } else {
                    AbstractC375870Ehi abstractC375870Ehi2 = (AbstractC375870Ehi) aLambdaS630S0200000_8.l0;
                    if (abstractC375870Ehi2 != null) {
                        abstractC375870Ehi2.yl1();
                    }
                }
            } else if (item != null) {
                NewAtMemberAdapterHorizontal newAtMemberAdapterHorizontal = (NewAtMemberAdapterHorizontal) aLambdaS630S0200000_8.l1;
                AbstractC375870Ehi abstractC375870Ehi3 = (AbstractC375870Ehi) aLambdaS630S0200000_8.l0;
                newAtMemberAdapterHorizontal.H.tryModifyAtIMContact(item);
                if (abstractC375870Ehi3 != null) {
                    abstractC375870Ehi3.wl1(item);
                }
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$6(ALambdaS630S0200000_8 aLambdaS630S0200000_8, Object obj, Object obj2, Object obj3) {
        List successList = (List) obj;
        List failedList = (List) obj2;
        Intrinsics.checkNotNullParameter(successList, "successList");
        Intrinsics.checkNotNullParameter(failedList, "failedList");
        GroupMemberAddFragment groupMemberAddFragment = (GroupMemberAddFragment) aLambdaS630S0200000_8.l1;
        groupMemberAddFragment.x = true;
        String str = groupMemberAddFragment.f10701t;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("invite fans result successList ");
        sb.append(successList.size());
        sb.append(" failedList ");
        sb.append(failedList.size());
        sb.append(" error ");
        sb.append((IMError) obj3);
        sb.append("  taskCount ");
        sb.append(((GroupMemberAddFragment) aLambdaS630S0200000_8.l1).z);
        IMLog.i(str, StringBuilderCache.release(sb));
        GroupMemberAddFragment groupMemberAddFragment2 = (GroupMemberAddFragment) aLambdaS630S0200000_8.l1;
        int i = groupMemberAddFragment2.z - 1;
        groupMemberAddFragment2.z = i;
        groupMemberAddFragment2.sW(i, groupMemberAddFragment2.x, groupMemberAddFragment2.y, null, null, true);
        List list = (List) aLambdaS630S0200000_8.l0;
        GroupMemberAddFragment groupMemberAddFragment3 = (GroupMemberAddFragment) aLambdaS630S0200000_8.l1;
        for (Object obj4 : list) {
            Set<String> setAl1 = groupMemberAddFragment3.UV().Al1();
            if (obj4 == null) {
                obj4 = "";
            }
            setAl1.add(obj4);
        }
        ((GroupMemberAddFragment) aLambdaS630S0200000_8.l1).UV().H -= ((List) aLambdaS630S0200000_8.l0).size();
        ((GroupMemberAddFragment) aLambdaS630S0200000_8.l1).UV().refresh();
        return Unit.INSTANCE;
    }
}
