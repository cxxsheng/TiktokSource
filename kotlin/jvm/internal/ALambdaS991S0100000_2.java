package kotlin.jvm.internal;

import X.C01IZ;
import X.C1288704uI;
import X.C13383055m;
import X.C1403605Up;
import X.C1433305cW;
import X.C1510005ot;
import X.C473780IbF;
import X.C739390Ssg;
import Y.ACListenerS40S0100000_2;
import android.view.View;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.livesdk.dispatch.instance.generated.DislikeProxy;
import com.bytedance.android.livesdk.schema.interfaces.IBaseCallbackSchemaHandler;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.im.business.cleanstoragepage.model.AttachmentType;
import com.ss.android.ugc.aweme.im.service.utils.IMLog2;
import com.ss.android.ugc.aweme.im.service.utils.IMModuleTag;
import com.ss.android.ugc.aweme.newdetail.component.feed.ugc.PoiUgcFlowFeedView;
import com.ss.android.ugc.aweme.poi.model.feed.PoiUgcFeedItem;
import com.ss.android.ugc.aweme.privacy.commonpanel.UserSelectAdapter;
import com.ss.android.ugc.aweme.privacy.commonpanel.UserSelectFragment;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.shortvideo.exclude.ExcludeListViewModel;
import com.ss.android.ugc.aweme.shortvideo.exclude.ui.ExcludeAdapter;
import com.ss.android.ugc.aweme.shortvideo.exclude.ui.ExcludeListFragment;
import com.ss.android.ugc.aweme.shortvideo.exclude.ui.ExcludeSearchFragment;
import com.ss.android.ugc.aweme.shortvideo.uikit.factory.CreativeStyleToastFactory;
import com.ss.android.ugc.tools.infosticker.view.internal.base.BaseInfoStickerListView;
import java.io.File;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;
import org.json.JSONException;

/* loaded from: classes23.dex */
public class ALambdaS991S0100000_2 extends Lambda implements Function3 {
    public final int $t;
    public Object l0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS991S0100000_2(C1433305cW c1433305cW, int i) {
        super(3);
        this.$t = i;
        this.l0 = c1433305cW;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS991S0100000_2(ExcludeAdapter excludeAdapter, int i) {
        super(3);
        this.$t = i;
        this.l0 = excludeAdapter;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS991S0100000_2(BaseInfoStickerListView baseInfoStickerListView, BaseInfoStickerListView<Object> baseInfoStickerListView2) {
        super(3);
        this.$t = baseInfoStickerListView2;
        this.l0 = baseInfoStickerListView;
    }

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
            case 9:
                return invoke$9(this, obj, obj2, obj3);
            case 10:
                return invoke$10(this, obj, obj2, obj3);
            case 11:
                return invoke$11(this, obj, obj2, obj3);
            case 12:
                return invoke$12(this, obj, obj2, obj3);
            case 13:
                return invoke$13(this, obj, obj2, obj3);
            case 14:
                return invoke$14(this, obj, obj2, obj3);
            case 15:
                return invoke$15(this, obj, obj2, obj3);
            default:
                return null;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS991S0100000_2(C13383055m c13383055m, int i) {
        super(3);
        this.$t = i;
        this.l0 = c13383055m;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS991S0100000_2(DislikeProxy dislikeProxy, int i) {
        super(3);
        this.$t = i;
        this.l0 = dislikeProxy;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS991S0100000_2(UserSelectFragment userSelectFragment, int i) {
        super(3);
        this.$t = i;
        this.l0 = userSelectFragment;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS991S0100000_2(C1288704uI c1288704uI, int i) {
        super(3);
        this.$t = i;
        this.l0 = c1288704uI;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS991S0100000_2(UserSelectAdapter userSelectAdapter, int i) {
        super(3);
        this.$t = i;
        this.l0 = userSelectAdapter;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS991S0100000_2(ExcludeListFragment excludeListFragment, int i) {
        super(3);
        this.$t = i;
        this.l0 = excludeListFragment;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS991S0100000_2(ExcludeSearchFragment excludeSearchFragment, int i) {
        super(3);
        this.$t = i;
        this.l0 = excludeSearchFragment;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS991S0100000_2(PoiUgcFlowFeedView poiUgcFlowFeedView, int i) {
        super(3);
        this.$t = i;
        this.l0 = poiUgcFlowFeedView;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS991S0100000_2 aLambdaS991S0100000_2, Object obj, Object obj2, Object obj3) {
        C1510005ot entry = (C1510005ot) obj;
        String fullSchema = (String) obj3;
        Intrinsics.checkNotNullParameter(entry, "entry");
        Intrinsics.checkNotNullParameter(fullSchema, "fullSchema");
        ((DislikeProxy) aLambdaS991S0100000_2.l0).LIZ.LIZ(entry, (IBaseCallbackSchemaHandler.SchemaCallback) obj2, fullSchema);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$4(ALambdaS991S0100000_2 aLambdaS991S0100000_2, Object obj, Object obj2, Object obj3) throws JSONException {
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        PoiUgcFeedItem feedItem = (PoiUgcFeedItem) obj2;
        int iIntValue = ((Number) obj3).intValue();
        Intrinsics.checkNotNullParameter(feedItem, "feedItem");
        ((PoiUgcFlowFeedView) aLambdaS991S0100000_2.l0).LJJLIIJ(zBooleanValue, feedItem, iIntValue, "pic");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$7(ALambdaS991S0100000_2 aLambdaS991S0100000_2, Object obj, Object obj2, Object obj3) {
        User user;
        ((Number) obj).intValue();
        boolean zBooleanValue = ((Boolean) obj3).booleanValue();
        UserSelectFragment userSelectFragment = (UserSelectFragment) aLambdaS991S0100000_2.l0;
        if (obj2 instanceof User) {
            user = (User) obj2;
        } else {
            user = null;
        }
        userSelectFragment.uV(user, zBooleanValue);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$8(ALambdaS991S0100000_2 aLambdaS991S0100000_2, Object obj, Object obj2, Object obj3) {
        ((Number) obj).intValue();
        ((UserSelectFragment) aLambdaS991S0100000_2.l0).uV(null, ((Boolean) obj3).booleanValue());
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$11(ALambdaS991S0100000_2 aLambdaS991S0100000_2, Object obj, Object obj2, Object obj3) {
        ((Number) obj).intValue();
        User user = (User) obj2;
        boolean zBooleanValue = ((Boolean) obj3).booleanValue();
        ExcludeListFragment excludeListFragment = (ExcludeListFragment) aLambdaS991S0100000_2.l0;
        C1403605Up c1403605Up = excludeListFragment.e;
        if (c1403605Up != null) {
            if (zBooleanValue && ((ArrayList) c1403605Up.a).size() >= 100) {
                CreativeStyleToastFactory.LIZLLL(excludeListFragment.getContext(), C739390Ssg.LIZJ(R.string.__res_0x7f117215), CreativeStyleToastFactory.ToastScene.PUBLISH);
            } else {
                c1403605Up.Yk1(user);
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$14(ALambdaS991S0100000_2 aLambdaS991S0100000_2, Object obj, Object obj2, Object obj3) {
        List<? extends User> list;
        Object orNull;
        Function1<User, Unit> function1;
        int iIntValue = ((Number) obj).intValue();
        int iIntValue2 = ((Number) obj2).intValue();
        View view = (View) obj3;
        Intrinsics.checkNotNullParameter(view, "view");
        if (iIntValue == 1 && (list = ((C13383055m) aLambdaS991S0100000_2.l0).a) != null && (orNull = CollectionsKt___CollectionsKt.getOrNull(list, iIntValue2)) != null && (function1 = ((C13383055m) aLambdaS991S0100000_2.l0).b) != 0) {
            function1.invoke(orNull);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$15(ALambdaS991S0100000_2 aLambdaS991S0100000_2, Object obj, Object obj2, Object obj3) {
        TextView title = (TextView) obj;
        TextView desc = (TextView) obj2;
        TextView button = (TextView) obj3;
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(desc, "desc");
        Intrinsics.checkNotNullParameter(button, "button");
        title.setText(R.string.__res_0x7f11b48d);
        desc.setText(R.string.__res_0x7f11b489);
        button.setText(R.string.__res_0x7f11b495);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(button, new ACListenerS40S0100000_2((BaseInfoStickerListView) aLambdaS991S0100000_2.l0, 4490));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$5(ALambdaS991S0100000_2 aLambdaS991S0100000_2, Object obj, Object obj2, Object obj3) {
        int iIntValue = ((Number) obj).intValue();
        C01IZ c01iz = (C01IZ) obj2;
        boolean zBooleanValue = ((Boolean) obj3).booleanValue();
        Function3<Integer, C01IZ, Boolean, Unit> function3 = ((UserSelectAdapter) aLambdaS991S0100000_2.l0).B;
        if (function3 != null) {
            function3.invoke(Integer.valueOf(iIntValue), c01iz, Boolean.valueOf(zBooleanValue));
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$6(ALambdaS991S0100000_2 aLambdaS991S0100000_2, Object obj, Object obj2, Object obj3) {
        int iIntValue = ((Number) obj).intValue();
        User user = (User) obj2;
        boolean zBooleanValue = ((Boolean) obj3).booleanValue();
        Function3<Integer, Object, Boolean, Unit> function3 = ((UserSelectAdapter) aLambdaS991S0100000_2.l0).A;
        if (function3 != null) {
            function3.invoke(Integer.valueOf(iIntValue), user, Boolean.valueOf(zBooleanValue));
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$9(ALambdaS991S0100000_2 aLambdaS991S0100000_2, Object obj, Object obj2, Object obj3) {
        int iIntValue = ((Number) obj).intValue();
        int iIntValue2 = ((Number) obj2).intValue();
        boolean zBooleanValue = ((Boolean) obj3).booleanValue();
        Function3<Integer, Integer, Boolean, Unit> function3 = ((ExcludeAdapter) aLambdaS991S0100000_2.l0).r;
        if (function3 != null) {
            function3.invoke(Integer.valueOf(iIntValue), Integer.valueOf(iIntValue2), Boolean.valueOf(zBooleanValue));
        }
        ((ExcludeAdapter) aLambdaS991S0100000_2.l0).notifyDataSetChanged();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS991S0100000_2 aLambdaS991S0100000_2, Object obj, Object obj2, Object obj3) {
        com.bytedance.android.live.base.model.user.User user;
        Function1<com.bytedance.android.live.base.model.user.User, Unit> function1;
        int iIntValue = ((Number) obj).intValue();
        int iIntValue2 = ((Number) obj2).intValue();
        View view = (View) obj3;
        Intrinsics.checkNotNullParameter(view, "view");
        if (iIntValue == 1) {
            try {
                List<? extends com.bytedance.android.live.base.model.user.User> list = ((C1288704uI) aLambdaS991S0100000_2.l0).a;
                if (list != null && (user = list.get(iIntValue2)) != null && (function1 = ((C1288704uI) aLambdaS991S0100000_2.l0).b) != null) {
                    function1.invoke(user);
                }
            } catch (IndexOutOfBoundsException e) {
                CatcherTrace.reportThrowable(e, "c.b.a.l.sea.im.sea.ui.SearchHeadListAdapter$onCreateViewHolder$1", "inv1", "java/lang/IndexOutOfBoundsException", ProfileManager.VERSION);
                ALogger.e(((C1288704uI) aLambdaS991S0100000_2.l0).c, "click position:[" + iIntValue2 + "] avatar error:" + e);
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$13(ALambdaS991S0100000_2 aLambdaS991S0100000_2, Object obj, Object obj2, Object obj3) {
        ((Number) obj).intValue();
        User user = (User) obj2;
        boolean zBooleanValue = ((Boolean) obj3).booleanValue();
        ExcludeSearchFragment excludeSearchFragment = (ExcludeSearchFragment) aLambdaS991S0100000_2.l0;
        C1403605Up c1403605Up = excludeSearchFragment.e;
        if (c1403605Up != null) {
            if (!zBooleanValue) {
                c1403605Up.Yk1(user);
            } else if (((ArrayList) c1403605Up.a).size() >= 100) {
                CreativeStyleToastFactory.LIZLLL(excludeSearchFragment.getContext(), C739390Ssg.LIZJ(R.string.__res_0x7f117215), CreativeStyleToastFactory.ToastScene.PUBLISH);
            } else {
                c1403605Up.Yk1(user);
                c1403605Up.d.setValue(user);
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS991S0100000_2 aLambdaS991S0100000_2, Object obj, Object obj2, Object obj3) {
        AttachmentType type = (AttachmentType) obj;
        File file = (File) obj2;
        long jLongValue = ((Number) obj3).longValue();
        Intrinsics.checkNotNullParameter(type, "type");
        if (jLongValue > 0 && file != null) {
            C473780IbF.LIZ(file);
            IMModuleTag iMModuleTag = IMModuleTag.CLEAR_CHAT_STORAGE;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("file is ");
            sb.append(file);
            sb.append(" size is ");
            sb.append(jLongValue);
            IMLog2.LIZ(iMModuleTag, StringBuilderCache.release(sb), null);
            C1433305cW c1433305cW = (C1433305cW) aLambdaS991S0100000_2.l0;
            c1433305cW.getClass();
            c1433305cW.LJII.remove(Integer.valueOf(type.ordinal()));
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS991S0100000_2 aLambdaS991S0100000_2, Object obj, Object obj2, Object obj3) {
        AttachmentType type = (AttachmentType) obj;
        long jLongValue = ((Number) obj3).longValue();
        Intrinsics.checkNotNullParameter(type, "type");
        C1433305cW c1433305cW = (C1433305cW) aLambdaS991S0100000_2.l0;
        c1433305cW.getClass();
        Long l = (Long) ((LinkedHashMap) c1433305cW.LJIIIIZZ).get(Integer.valueOf(type.ordinal()));
        if (l != null) {
            c1433305cW.LJIIIIZZ.put(Integer.valueOf(type.ordinal()), Long.valueOf(l.longValue() + jLongValue));
        } else {
            c1433305cW.LJIIIIZZ.put(Integer.valueOf(type.ordinal()), Long.valueOf(jLongValue));
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x006f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$10(kotlin.jvm.internal.ALambdaS991S0100000_2 r7, java.lang.Object r8, java.lang.Object r9, java.lang.Object r10) {
        /*
            java.lang.Number r8 = (java.lang.Number) r8
            int r1 = r8.intValue()
            com.ss.android.ugc.aweme.profile.model.User r9 = (com.ss.android.ugc.aweme.profile.model.User) r9
            java.lang.Boolean r10 = (java.lang.Boolean) r10
            boolean r3 = r10.booleanValue()
            java.lang.Object r0 = r7.l0
            com.ss.android.ugc.aweme.shortvideo.exclude.ui.ExcludeAdapter r0 = (com.ss.android.ugc.aweme.shortvideo.exclude.ui.ExcludeAdapter) r0
            kotlin.jvm.functions.Function3<java.lang.Integer, com.ss.android.ugc.aweme.profile.model.User, java.lang.Boolean, kotlin.Unit> r2 = r0.q
            if (r2 == 0) goto L21
            java.lang.Integer r1 = java.lang.Integer.valueOf(r1)
            java.lang.Boolean r0 = java.lang.Boolean.valueOf(r3)
            r2.invoke(r1, r9, r0)
        L21:
            java.lang.Object r0 = r7.l0
            com.ss.android.ugc.aweme.shortvideo.exclude.ui.ExcludeAdapter r0 = (com.ss.android.ugc.aweme.shortvideo.exclude.ui.ExcludeAdapter) r0
            java.util.List<T> r1 = r0.f3277m
            java.lang.String r0 = "access$getMItems$p$s589873205(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r0)
            java.util.ArrayList r6 = new java.util.ArrayList
            r0 = 10
            int r0 = kotlin.collections.CollectionsKt.collectionSizeOrDefault(r1, r0)
            r6.<init>(r0)
            java.util.Iterator r5 = r1.iterator()
            r3 = 0
        L3c:
            boolean r0 = r5.hasNext()
            r4 = -1
            if (r0 == 0) goto L71
            java.lang.Object r1 = r5.next()
            int r2 = r3 + 1
            if (r3 >= 0) goto L4e
            kotlin.collections.CollectionsKt.throwIndexOverflow()
        L4e:
            boolean r0 = r1 instanceof com.ss.android.ugc.aweme.profile.model.User
            if (r0 == 0) goto L6f
            com.ss.android.ugc.aweme.profile.model.User r1 = (com.ss.android.ugc.aweme.profile.model.User) r1
            java.lang.String r1 = r1.getUid()
            if (r9 == 0) goto L6d
            java.lang.String r0 = r9.getUid()
        L5e:
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
            if (r0 == 0) goto L6f
        L64:
            java.lang.Integer r0 = java.lang.Integer.valueOf(r3)
            r6.add(r0)
            r3 = r2
            goto L3c
        L6d:
            r0 = 0
            goto L5e
        L6f:
            r3 = -1
            goto L64
        L71:
            java.util.ArrayList r3 = new java.util.ArrayList
            r3.<init>()
            java.util.Iterator r2 = r6.iterator()
        L7a:
            boolean r0 = r2.hasNext()
            if (r0 == 0) goto L91
            java.lang.Object r1 = r2.next()
            r0 = r1
            java.lang.Number r0 = (java.lang.Number) r0
            int r0 = r0.intValue()
            if (r0 == r4) goto L7a
            r3.add(r1)
            goto L7a
        L91:
            java.lang.Object r2 = r7.l0
            com.ss.android.ugc.aweme.shortvideo.exclude.ui.ExcludeAdapter r2 = (com.ss.android.ugc.aweme.shortvideo.exclude.ui.ExcludeAdapter) r2
            java.util.Iterator r1 = r3.iterator()
        L99:
            boolean r0 = r1.hasNext()
            if (r0 == 0) goto Lad
            java.lang.Object r0 = r1.next()
            java.lang.Number r0 = (java.lang.Number) r0
            int r0 = r0.intValue()
            r2.notifyItemChanged(r0)
            goto L99
        Lad:
            java.lang.Object r0 = r7.l0
            com.ss.android.ugc.aweme.shortvideo.exclude.ui.ExcludeAdapter r0 = (com.ss.android.ugc.aweme.shortvideo.exclude.ui.ExcludeAdapter) r0
            androidx.fragment.app.Fragment r0 = r0.o
            androidx.fragment.app.FragmentActivity r0 = r0.getActivity()
            if (r0 == 0) goto Lcc
            androidx.lifecycle.ViewModelProvider r1 = androidx.lifecycle.ViewModelProviders.of(r0)
            java.lang.Class<X.05Up> r0 = X.C1403605Up.class
            androidx.lifecycle.ViewModel r0 = r1.get(r0)
            X.05Up r0 = (X.C1403605Up) r0
            androidx.lifecycle.MutableLiveData<kotlin.Unit> r1 = r0.i
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            r1.setValue(r0)
        Lcc:
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS991S0100000_2.invoke$10(kotlin.jvm.internal.ALambdaS991S0100000_2, java.lang.Object, java.lang.Object, java.lang.Object):java.lang.Object");
    }

    public static /* bridge */ /* synthetic */ Object invoke$12(ALambdaS991S0100000_2 aLambdaS991S0100000_2, Object obj, Object obj2, Object obj3) {
        ExcludeListFragment excludeListFragment;
        C1403605Up c1403605Up;
        ((Number) obj).intValue();
        int iIntValue = ((Number) obj2).intValue();
        boolean zBooleanValue = ((Boolean) obj3).booleanValue();
        if (iIntValue == 0 && (c1403605Up = (excludeListFragment = (ExcludeListFragment) aLambdaS991S0100000_2.l0).e) != null) {
            ExcludeListViewModel excludeListViewModel = null;
            if (!zBooleanValue) {
                ExcludeListViewModel excludeListViewModel2 = excludeListFragment.d;
                if (excludeListViewModel2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mExcludeListViewModel");
                } else {
                    excludeListViewModel = excludeListViewModel2;
                }
                c1403605Up.Zk1(excludeListViewModel.e);
            } else if (((ArrayList) c1403605Up.a).size() >= 100) {
                CreativeStyleToastFactory.LIZLLL(excludeListFragment.getContext(), C739390Ssg.LIZJ(R.string.__res_0x7f117215), CreativeStyleToastFactory.ToastScene.PUBLISH);
            } else {
                int size = 100 - ((ArrayList) c1403605Up.a).size();
                ExcludeListViewModel excludeListViewModel3 = excludeListFragment.d;
                if (excludeListViewModel3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mExcludeListViewModel");
                } else {
                    excludeListViewModel = excludeListViewModel3;
                }
                List<User> list = excludeListViewModel.e;
                ArrayList arrayList = new ArrayList();
                Iterator it = ((ArrayList) list).iterator();
                int i = 0;
                while (it.hasNext()) {
                    Object next = it.next();
                    int i2 = i + 1;
                    if (i < 0) {
                        CollectionsKt__CollectionsKt.throwIndexOverflow();
                    }
                    if (i < size) {
                        arrayList.add(next);
                    }
                    i = i2;
                }
                c1403605Up.Zk1(CollectionsKt___CollectionsKt.toMutableList((Collection) arrayList));
            }
        }
        return Unit.INSTANCE;
    }
}
