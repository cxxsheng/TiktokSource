package kotlin.jvm.internal;

import X.C0FF8;
import X.C1740710vI2;
import X.C1745020vOz;
import X.C1754620veT;
import X.C1838840xqJ;
import X.C1854550yFe;
import X.C376700Ej3;
import X.C376790EjC;
import X.C376970EjU;
import X.C396920FaZ;
import X.InterfaceC1836980xnJ;
import X.InterfaceC377340Ek5;
import android.content.Context;
import android.graphics.Bitmap;
import android.view.View;
import android.widget.RemoteViews;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.im.sdk.chat.utils.RtcChatCallHelper;
import com.ss.android.ugc.aweme.im.sdk.core.ConversationExtKt;
import com.ss.android.ugc.aweme.im.sdk.core.IMUserRepository;
import com.ss.android.ugc.aweme.im.sdk.core.UserRequestParam;
import com.ss.android.ugc.aweme.im.sdk.group.viewmodel.GroupMemberVideoChatViewModel;
import com.ss.android.ugc.aweme.im.service.model.CheckMsgInfo;
import com.ss.android.ugc.aweme.im.service.model.IMUser;
import com.ss.android.ugc.aweme.localize.common.utils.LocalizeLog;
import com.ss.android.ugc.aweme.localize.data.database.wcdb.WCDBDatabase;
import com.ss.android.ugc.aweme.sticker.core.RecordStickerLogicComponent;
import com.ss.android.ugc.aweme.utils.ThreadExtensionKt;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import com.tencent.wcdb.orm.Field;
import com.tencent.wcdb.orm.TableBinding;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Ref;
import kotlin.text.StringsKt__StringNumberConversionsKt;

/* loaded from: classes54.dex */
public class ALambdaS90S1200000_8 extends Lambda implements Function1 {
    public final int $t;
    public Object l1;
    public Object l2;
    public String s0;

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

    public static /* bridge */ /* synthetic */ Object invoke$6(ALambdaS90S1200000_8 aLambdaS90S1200000_8, Object obj) {
        String it = (String) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        ThreadExtensionKt.LIZIZ(new ALambdaS35S2200000_8((RecordStickerLogicComponent) aLambdaS90S1200000_8.l2, aLambdaS90S1200000_8.s0, it, (Effect) aLambdaS90S1200000_8.l1, 1));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$5(ALambdaS90S1200000_8 aLambdaS90S1200000_8, Object obj) {
        if (((Number) obj).intValue() > 0) {
            ((Ref.BooleanRef) aLambdaS90S1200000_8.l1).element = true;
            C376790EjC.LJIIIIZZ(2, aLambdaS90S1200000_8.s0);
            C376790EjC.LJII(aLambdaS90S1200000_8.s0, ((C376700Ej3) aLambdaS90S1200000_8.l2).LIZ, "migrate");
            C376790EjC.LJIIJ(aLambdaS90S1200000_8.s0, true);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS90S1200000_8 aLambdaS90S1200000_8, Object obj) {
        Bitmap bitmap;
        Map it = (Map) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        String str = aLambdaS90S1200000_8.s0;
        if (str != null && str.length() != 0) {
            bitmap = (Bitmap) it.get(aLambdaS90S1200000_8.s0);
        } else {
            bitmap = null;
        }
        if (bitmap != null && !bitmap.isRecycled()) {
            try {
                ((RemoteViews) aLambdaS90S1200000_8.l2).setImageViewBitmap(R.id.cc, bitmap);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.ug.exp.w.TaskPageMiuiWidgetStyleUtil$getSingleBubbleViews$2", "inv1", "java/lang/Exception", ProfileManager.VERSION);
                ((RemoteViews) aLambdaS90S1200000_8.l2).setImageViewResource(R.id.cc, R.drawable.__res_0x7f080167);
            }
        } else {
            ((RemoteViews) aLambdaS90S1200000_8.l2).setImageViewResource(R.id.cc, R.drawable.__res_0x7f080167);
        }
        ((Function1) aLambdaS90S1200000_8.l1).invoke((RemoteViews) aLambdaS90S1200000_8.l2);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS90S1200000_8 aLambdaS90S1200000_8, Object obj) {
        View it = (View) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        List<IMUser> invalidMembers = ((CheckMsgInfo) aLambdaS90S1200000_8.l2).getInvalidMembers();
        if (invalidMembers != null) {
            String str = aLambdaS90S1200000_8.s0;
            InterfaceC1836980xnJ interfaceC1836980xnJJoin = C1838840xqJ.LIZIZ.join();
            ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(invalidMembers, 10));
            Iterator<T> it2 = invalidMembers.iterator();
            while (it2.hasNext()) {
                String uid = ((IMUser) it2.next()).getUid();
                if (uid == null) {
                    uid = "";
                }
                arrayList.add(uid);
            }
            interfaceC1836980xnJJoin.LJIIIZ(str, arrayList, false, 0, null, null);
        }
        C1745020vOz.LJ((Context) aLambdaS90S1200000_8.l1, C1740710vI2.LIZJ().getResources().getString(R.string.__res_0x7f11412e));
        C1854550yFe.LJJLIIIJLJLI("start", "group_agree", "confirm", aLambdaS90S1200000_8.s0, ((CheckMsgInfo) aLambdaS90S1200000_8.l2).getInvalidMembers());
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS90S1200000_8 aLambdaS90S1200000_8, Object obj) {
        IMUser iMUser = (IMUser) obj;
        if (iMUser != null) {
            ((Function1) aLambdaS90S1200000_8.l2).invoke(iMUser);
        } else {
            String str = aLambdaS90S1200000_8.s0;
            Function1 function1 = (Function1) aLambdaS90S1200000_8.l2;
            Function0 function0 = (Function0) aLambdaS90S1200000_8.l1;
            C0FF8 c0ff8 = new C0FF8();
            UserRequestParam userRequestParam = c0ff8.LIZ;
            userRequestParam.LJ = "SparkToyGuideRewardPopup - create (companion) - net";
            userRequestParam.LIZ = str;
            c0ff8.LIZ.LIZIZ = ConversationExtKt.LJIJI(C1754620veT.LIZJ(str));
            c0ff8.LIZIZ(UserRequestParam.Scene.NET);
            IMUserRepository.LJIILJJIL(c0ff8.LIZ, new ALambdaS477S0200000_4(function1, (Function1<? super IMUser, Unit>) function0, (Function0<Unit>) 47));
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$4(ALambdaS90S1200000_8 aLambdaS90S1200000_8, Object obj) throws IOException {
        String strJoinToString$default;
        Unit it = (Unit) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        Field[] fieldArrAllBindingFields = ((TableBinding) aLambdaS90S1200000_8.l1).allBindingFields();
        if (fieldArrAllBindingFields != null) {
            strJoinToString$default = ArraysKt___ArraysKt.joinToString$default(fieldArrAllBindingFields, (CharSequence) null, (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, AFLambdaS360S0000000_8.get$arr$(253), 31, (Object) null);
        } else {
            strJoinToString$default = null;
        }
        ConcurrentHashMap<String, InterfaceC377340Ek5> concurrentHashMap = LocalizeLog.LIZ;
        InterfaceC377340Ek5 interfaceC377340Ek5LIZLLL = LocalizeLog.LIZLLL(aLambdaS90S1200000_8.s0);
        C376970EjU c376970EjU = C376970EjU.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("create table success, columns:(");
        sb.append(strJoinToString$default);
        sb.append(')');
        interfaceC377340Ek5LIZLLL.LIZ(c376970EjU, StringBuilderCache.release(sb));
        ((WCDBDatabase) aLambdaS90S1200000_8.l2).LIZIZ.LIZ(aLambdaS90S1200000_8.s0, true);
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS90S1200000_8 aLambdaS90S1200000_8, Object obj) {
        long jLongValue;
        String str;
        List uidList = (List) obj;
        Intrinsics.checkNotNullParameter(uidList, "uidList");
        List list = (List) aLambdaS90S1200000_8.l1;
        String str2 = aLambdaS90S1200000_8.s0;
        C396920FaZ c396920FaZ = (C396920FaZ) aLambdaS90S1200000_8.l2;
        ArrayList arrayList = new ArrayList();
        for (Object obj2 : list) {
            Pair pair = (Pair) obj2;
            ArrayList arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(uidList, 10));
            Iterator it = uidList.iterator();
            while (it.hasNext()) {
                arrayList2.add(Long.valueOf(((Number) ((Pair) it.next()).getFirst()).longValue()));
            }
            if (true ^ arrayList2.contains(pair.getFirst())) {
                arrayList.add(obj2);
            }
        }
        Long longOrNull = StringsKt__StringNumberConversionsKt.toLongOrNull(str2);
        if (longOrNull != null) {
            jLongValue = longOrNull.longValue();
        } else {
            jLongValue = 0;
        }
        String str3 = ((GroupMemberVideoChatViewModel) c396920FaZ.UV()).C;
        if (str3 != null && str3.length() != 0) {
            str = "avatar";
        } else {
            str = null;
        }
        RtcChatCallHelper.LJFF(jLongValue, arrayList, null, str, c396920FaZ.x, new ALambdaS839S0100000_8(c396920FaZ, 277));
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS90S1200000_8(List list, List<Pair<Long, String>> list2, String str, C396920FaZ c396920FaZ) {
        super(1);
        this.$t = c396920FaZ;
        this.l1 = list;
        this.s0 = list2;
        this.l2 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS90S1200000_8(String str, String str2, RemoteViews remoteViews, Function1<? super RemoteViews, Unit> function1) {
        super(1);
        this.$t = function1;
        this.s0 = str;
        this.l2 = str2;
        this.l1 = remoteViews;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS90S1200000_8(Function1 function1, Function1<? super IMUser, Unit> function12, String str, Function0<Unit> function0) {
        super(1);
        this.$t = function0;
        this.l2 = function1;
        this.s0 = function12;
        this.l1 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS90S1200000_8(RecordStickerLogicComponent recordStickerLogicComponent, String str, Effect effect, int i) {
        super(1);
        this.$t = i;
        this.l2 = recordStickerLogicComponent;
        this.s0 = str;
        this.l1 = effect;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS90S1200000_8(TableBinding tableBinding, TableBinding<?> tableBinding2, String str, WCDBDatabase wCDBDatabase) {
        super(1);
        this.$t = wCDBDatabase;
        this.l1 = tableBinding;
        this.s0 = tableBinding2;
        this.l2 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS90S1200000_8(CheckMsgInfo checkMsgInfo, Context context, String str, int i) {
        super(1);
        this.$t = i;
        this.l2 = checkMsgInfo;
        this.l1 = context;
        this.s0 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS90S1200000_8(Ref.BooleanRef booleanRef, String str, C376700Ej3 c376700Ej3, int i) {
        super(1);
        this.$t = i;
        this.l1 = booleanRef;
        this.s0 = str;
        this.l2 = c376700Ej3;
    }
}
