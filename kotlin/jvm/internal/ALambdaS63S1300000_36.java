package kotlin.jvm.internal;

import X.C1512350pLi;
import X.C1754620veT;
import X.C1839580xrV;
import X.C1839780xrp;
import X.C1839890xs0;
import X.C1840940xth;
import X.C1841200xu7;
import X.C1850490y96;
import X.C1853590yE6;
import X.C1858430yLu;
import X.InterfaceC1512360pLj;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.android.ttcjpaysdk.base.ktextension.CJPayKotlinExtensionsKt;
import com.bytedance.ies.dmt.ui.widget.DmtStatusView;
import com.bytedance.im.core.model.Conversation;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.android.material.bottomsheet.BottomSheetDialog;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.im.IMProxy;
import com.ss.android.ugc.aweme.im.sdk.chat.group.model.IMMember;
import com.ss.android.ugc.aweme.im.sdk.relations.core.onlinelist.model.RecommendFriendsInfo;
import com.ss.android.ugc.aweme.im.sdk.utils.UpsetSettingsExtHelper;
import com.ss.android.ugc.aweme.im.service.experiment.IMReduceRecommendGlobalTextExp;
import com.ss.android.ugc.aweme.im.service.model.ContactParams;
import com.ss.android.ugc.aweme.im.service.model.ICellInterceptorPanelEventListener;
import com.ss.android.ugc.aweme.im.service.model.IMContact;
import com.ss.android.ugc.aweme.im.service.model.IMUser;
import com.ss.android.ugc.aweme.im.service.model.ListParams;
import com.ss.android.ugc.aweme.im.service.model.PanelEvent;
import com.ss.android.ugc.aweme.im.service.model.SearchHeightType;
import com.ss.android.ugc.aweme.im.service.model.SearchParams;
import com.ss.android.ugc.aweme.im.service.model.ShowType;
import com.ss.android.ugc.aweme.im.service.model.relationpanel.IMContactSelectDataConfig;
import com.ss.android.ugc.aweme.im.service.service.IExternalContactSelectPanelService;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes31.dex */
public class ALambdaS63S1300000_36 extends Lambda implements Function1 {
    public final int $t;
    public Object l1;
    public Object l2;
    public Object l3;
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
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS63S1300000_36 aLambdaS63S1300000_36, Object obj) {
        C1850490y96 c1850490y96 = (C1850490y96) aLambdaS63S1300000_36.l3;
        List list = (List) aLambdaS63S1300000_36.l2;
        RecommendFriendsInfo recommendFriendsInfo = (RecommendFriendsInfo) aLambdaS63S1300000_36.l1;
        String str = aLambdaS63S1300000_36.s0;
        c1850490y96.getClass();
        list.add(new C1853590yE6(recommendFriendsInfo, R.drawable.im_ic_online_list_long_press_menu_reduce_recommend, IMReduceRecommendGlobalTextExp.LIZ(), new ALambdaS63S1300000_36(recommendFriendsInfo, c1850490y96, str, (IMUser) obj, 1)));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS63S1300000_36 aLambdaS63S1300000_36, Object obj) {
        UpsetSettingsExtHelper.LIZIZ((Conversation) aLambdaS63S1300000_36.l1, (List) aLambdaS63S1300000_36.l3);
        C1754620veT.LIZ(aLambdaS63S1300000_36.s0).LJJI(aLambdaS63S1300000_36.s0);
        Function0 function0 = (Function0) aLambdaS63S1300000_36.l2;
        if (function0 != null) {
            function0.invoke();
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$4(ALambdaS63S1300000_36 aLambdaS63S1300000_36, Object obj) {
        UpsetSettingsExtHelper.LIZIZ((Conversation) aLambdaS63S1300000_36.l1, (List) aLambdaS63S1300000_36.l3);
        C1754620veT.LIZ(aLambdaS63S1300000_36.s0).LJJI(aLambdaS63S1300000_36.s0);
        Function0 function0 = (Function0) aLambdaS63S1300000_36.l2;
        if (function0 != null) {
            function0.invoke();
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS63S1300000_36 aLambdaS63S1300000_36, Object obj) {
        List list = (List) obj;
        IMContactSelectDataConfig iMContactSelectDataConfig = new IMContactSelectDataConfig();
        List<C1839780xrp> list2 = iMContactSelectDataConfig.LIZ;
        C1839780xrp c1839780xrp = new C1839780xrp();
        ArrayList arrayList = null;
        List listListOf = CollectionsKt__CollectionsJVMKt.listOf(new C1840940xth("filter_self", null));
        List<C1841200xu7> list3 = c1839780xrp.LIZ;
        C1841200xu7 c1841200xu7 = new C1841200xu7("inject_user_2", 0, 0, null, listListOf, null, 0, 238);
        if (list != null) {
            arrayList = new ArrayList();
            Iterator it = list.iterator();
            while (it.hasNext()) {
                IMUser imUser = ((IMMember) it.next()).getImUser();
                if (imUser != null) {
                    arrayList.add(imUser);
                }
            }
        }
        c1841200xu7.LJIIJ = arrayList;
        list3.add(c1841200xu7);
        list2.add(c1839780xrp);
        IExternalContactSelectPanelService contactSelectPanelService = IMProxy.get().getContactSelectPanelService();
        FragmentActivity fragmentActivity = (FragmentActivity) aLambdaS63S1300000_36.l1;
        ContactParams.Builder builder = new ContactParams.Builder();
        SearchParams.Builder builder2 = new SearchParams.Builder();
        builder2.searchHeightType(SearchHeightType.SHORT);
        SearchParams searchParamsBuild = builder2.build();
        ContactParams contactParams = builder.LIZ;
        contactParams.LJI = searchParamsBuild;
        contactParams.LJIILJJIL = aLambdaS63S1300000_36.s0;
        C1839890xs0 c1839890xs0 = new C1839890xs0();
        C1512350pLi c1512350pLi = (C1512350pLi) aLambdaS63S1300000_36.l3;
        Integer num = c1512350pLi.LIZJ;
        if (num != null) {
            c1839890xs0.LIZIZ(num.intValue());
        }
        String str = c1512350pLi.LIZIZ;
        if (str != null && (!StringsKt__StringsKt.isBlank(str))) {
            c1839890xs0.LIZJ = str;
        }
        builder.LIZ.LJ = c1839890xs0.LIZ();
        ListParams.Builder builder3 = new ListParams.Builder();
        builder3.showType(ShowType.SHORT);
        builder3.chooseMode(C1839580xrV.LIZIZ);
        builder3.contactListConfig(iMContactSelectDataConfig);
        FrameLayout frameLayout = new FrameLayout((FragmentActivity) aLambdaS63S1300000_36.l1);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(frameLayout, new ViewGroup.LayoutParams(-1, -1));
        builder3.getClass();
        builder3.LJIJ = frameLayout;
        final InterfaceC1512360pLj interfaceC1512360pLj = (InterfaceC1512360pLj) aLambdaS63S1300000_36.l2;
        builder3.cellInterceptor(new ICellInterceptorPanelEventListener() { // from class: X.0xrE
            @Override // com.ss.android.ugc.aweme.im.service.model.ICellInterceptorPanelEventListener
            public final void LIZJ(boolean z) {
            }

            @Override // com.ss.android.ugc.aweme.im.service.model.ICellInterceptorPanelEventListener, com.ss.android.ugc.aweme.im.service.model.IPanelEventListener
            public void onPanelEvent(PanelEvent panelEvent) {
                ICellInterceptorPanelEventListener.DefaultImpls.onPanelEvent(this, panelEvent);
            }

            @Override // com.ss.android.ugc.aweme.im.service.model.ICellInterceptorPanelEventListener
            public final void onShow(BottomSheetDialog bottomSheetDialog) {
                ICellInterceptorPanelEventListener.DefaultImpls.onShow(this, bottomSheetDialog);
            }

            @Override // com.ss.android.ugc.aweme.im.service.model.ICellInterceptorPanelEventListener
            public final void LIZ(DmtStatusView statusView) {
                Intrinsics.checkNotNullParameter(statusView, "statusView");
            }

            @Override // com.ss.android.ugc.aweme.im.service.model.ICellInterceptorPanelEventListener
            public final void LJ(PanelEvent panelEvent) {
                Intrinsics.checkNotNullParameter(panelEvent, "panelEvent");
            }

            @Override // com.ss.android.ugc.aweme.im.service.model.ICellInterceptorPanelEventListener
            public final boolean LIZLLL(View view, PanelEvent panelEventBeforeInterceptor, BottomSheetDialog bottomSheetDialog, InterfaceC1838970xqW interfaceC1838970xqW) {
                String secUid;
                Intrinsics.checkNotNullParameter(panelEventBeforeInterceptor, "panelEventBeforeInterceptor");
                StringBuilder sb = StringBuilderCache.get();
                sb.append("onCellClick with selectSecUid:");
                IMContact imContact = panelEventBeforeInterceptor.getImContact();
                if (imContact == null || (secUid = imContact.getSecUid()) == null) {
                    secUid = "";
                }
                sb.append(secUid);
                C0MRZ.LIZJ("SelectPanelUtils", StringBuilderCache.release(sb));
                interfaceC1512360pLj.LIZ(panelEventBeforeInterceptor.getImContact());
                if (panelEventBeforeInterceptor.getImContact() != null && bottomSheetDialog != null) {
                    CJPayKotlinExtensionsKt.dismissSafely(bottomSheetDialog);
                    return true;
                }
                return true;
            }
        });
        builder.LIZIZ(builder3.build());
        HashMap<String, String> map = ((C1512350pLi) aLambdaS63S1300000_36.l3).LIZ;
        if (map != null) {
            builder.LIZJ(map);
        }
        contactSelectPanelService.startContactSelectPanel(fragmentActivity, builder.build());
        return Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:25:0x005c  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0075  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x0091  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x0129 A[PHI: r0
      0x0129: PHI (r0v51 java.lang.String) = (r0v26 java.lang.String), (r0v55 java.lang.String) binds: [B:53:0x0123, B:22:0x0052] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$1(kotlin.jvm.internal.ALambdaS63S1300000_36 r8, java.lang.Object r9) {
        /*
            Method dump skipped, instructions count: 327
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS63S1300000_36.invoke$1(kotlin.jvm.internal.ALambdaS63S1300000_36, java.lang.Object):java.lang.Object");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS63S1300000_36(C1850490y96 c1850490y96, C1850490y96 c1850490y962, List<C1853590yE6> list, RecommendFriendsInfo recommendFriendsInfo, String str) {
        super(1);
        this.$t = str;
        this.l3 = c1850490y96;
        this.l2 = c1850490y962;
        this.l1 = list;
        this.s0 = recommendFriendsInfo;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS63S1300000_36(FragmentActivity fragmentActivity, String str, C1512350pLi c1512350pLi, InterfaceC1512360pLj interfaceC1512360pLj, int i) {
        super(1);
        this.$t = i;
        this.l1 = fragmentActivity;
        this.s0 = str;
        this.l3 = c1512350pLi;
        this.l2 = interfaceC1512360pLj;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS63S1300000_36(Conversation conversation, Conversation conversation2, List<C1858430yLu> list, String str, Function0<Unit> function0) {
        super(1);
        this.$t = function0;
        this.l1 = conversation;
        this.l3 = conversation2;
        this.s0 = list;
        this.l2 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS63S1300000_36(RecommendFriendsInfo recommendFriendsInfo, C1850490y96 c1850490y96, String str, IMContact iMContact, int i) {
        super(1);
        this.$t = i;
        this.l2 = recommendFriendsInfo;
        this.l3 = c1850490y96;
        this.s0 = str;
        this.l1 = iMContact;
    }
}
