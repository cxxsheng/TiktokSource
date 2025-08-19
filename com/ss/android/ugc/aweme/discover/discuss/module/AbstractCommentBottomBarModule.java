package com.ss.android.ugc.aweme.discover.discuss.module;

import X.C0Z12;
import X.C0Z4H;
import X.C0ZHL;
import X.C0ZHW;
import X.C1032060cr3;
import X.C1051100dLl;
import X.C1071150ds6;
import X.C1181120gjT;
import X.C1972707hK;
import X.C528901v2;
import X.C874120YAt;
import X.C882420Ycn;
import X.C896350YzG;
import X.C896360YzH;
import X.C898510Z6o;
import X.InterfaceC1071160ds7;
import X.InterfaceC887610YlA;
import X.InterfaceC887880Ylb;
import X.InterfaceC894620YwT;
import X.InterfaceC899430ZAc;
import X.ViewOnClickListenerC1210904hk;
import Y.ACListenerS42S0100000_4;
import Y.AObjectS159S0100000_21;
import Y.AObjectS80S0200000_24;
import android.content.Context;
import android.view.View;
import android.widget.LinearLayout;
import androidx.fragment.app.Fragment;
import com.GlobalProxyLancet;
import com.google.common.base.CaseFormat;
import com.ss.android.ugc.aweme.comment.input.InputContent;
import com.ss.android.ugc.aweme.comment.model.Comment;
import com.ss.android.ugc.aweme.comment.param.VideoCommentPageParam;
import com.ss.android.ugc.aweme.comment.services.AwemeCommentCount;
import com.ss.android.ugc.aweme.compat.nullable.Observer;
import com.ss.android.ugc.aweme.discover.discuss.comment.CommentJumpUtils;
import com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.BaseModule;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.aweme.utils.FormatExtensionKtKt;
import com.ss.ugc.android.cachalot.core.model.FeedModel;
import com.ss.ugc.android.cachalot.core.model.FlatFeedModelToListHelper;
import com.ss.ugc.android.cachalot.core.model.FlatFeedModelToListHelperKt;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.WeakHashMap;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS72S1000000_21;
import kotlin.jvm.internal.ALambdaS852S0100000_21;
import kotlin.jvm.internal.ALambdaS855S0100000_24;
import kotlin.jvm.internal.Intrinsics;
import org.greenrobot.eventbus.Subscribe;

/* loaded from: classes18.dex */
public abstract class AbstractCommentBottomBarModule extends BaseModule implements InterfaceC899430ZAc {
    public final ACListenerS42S0100000_4 d = new ACListenerS42S0100000_4(this, 227);
    public final ViewOnClickListenerC1210904hk e = ViewOnClickListenerC1210904hk.a;
    public final Lazy f = LazyKt__LazyJVMKt.lazy(new ALambdaS852S0100000_21(this, 299));
    public final Lazy g = LazyKt__LazyJVMKt.lazy(new ALambdaS852S0100000_21(this, 300));
    public final Lazy h = LazyKt__LazyJVMKt.lazy(new ALambdaS855S0100000_24(this, 448));
    public InterfaceC1071160ds7 i;
    public C896350YzG j;
    public InputContent k;

    public abstract int I0(FeedModel feedModel, Comment comment, C896350YzG c896350YzG);

    public abstract int L0(InterfaceC887610YlA interfaceC887610YlA);

    public abstract void Q0(int i);

    public View.OnClickListener K0() {
        return this.e;
    }

    @Override // com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.BaseModule, com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.IModule
    public final void onDetach() {
        super.onDetach();
        EventBusWrapper.unregister(this);
    }

    public final boolean M0() {
        String strLJII;
        C896350YzG c896350YzG = this.j;
        if (c896350YzG != null && !c896350YzG.LIZLLL()) {
            C896350YzG c896350YzG2 = this.j;
            if (c896350YzG2 != null) {
                strLJII = c896350YzG2.LJII();
            } else {
                strLJII = null;
            }
            if (Intrinsics.areEqual(strLJII, "hotspot_fusion_ai_bar")) {
                return true;
            }
            return false;
        }
        return false;
    }

    public final boolean N0() {
        String strLJII;
        C896350YzG c896350YzG = this.j;
        if (c896350YzG != null && !c896350YzG.LIZLLL()) {
            C896350YzG c896350YzG2 = this.j;
            if (c896350YzG2 != null) {
                strLJII = c896350YzG2.LJII();
            } else {
                strLJII = null;
            }
            if (Intrinsics.areEqual(strLJII, "challenge_interest")) {
                return true;
            }
            return false;
        }
        return false;
    }

    @Override // X.InterfaceC899430ZAc
    public final int getHeight() {
        View view;
        InterfaceC1071160ds7 interfaceC1071160ds7 = this.i;
        if (interfaceC1071160ds7 != null && (view = interfaceC1071160ds7.getView()) != null) {
            return view.getHeight();
        }
        return 0;
    }

    public void P0() {
        Object obj;
        Object next;
        C0ZHL c0zhlB0 = B0();
        if (c0zhlB0 == null) {
            return;
        }
        Iterator<T> it = c0zhlB0.LIZLLL.LIZIZ().iterator();
        while (true) {
            obj = null;
            if (it.hasNext()) {
                next = it.next();
                if (next instanceof InterfaceC894620YwT) {
                    break;
                }
            } else {
                next = null;
                break;
            }
        }
        if (next instanceof InterfaceC894620YwT) {
            obj = next;
        }
        InterfaceC894620YwT interfaceC894620YwT = (InterfaceC894620YwT) obj;
        if (interfaceC894620YwT == null) {
            return;
        }
        interfaceC894620YwT.reset();
    }

    @Override // com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.BaseModule, com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.IModule
    public final void u(C0ZHL moduleContext) {
        Intrinsics.checkNotNullParameter(moduleContext, "moduleContext");
        super.u(moduleContext);
        EventBusWrapper.register(this);
    }

    @Override // com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.BaseModule, com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.IModule
    public void LLLLLLLZIL(C0ZHL moduleContext) {
        Intrinsics.checkNotNullParameter(moduleContext, "moduleContext");
        super.LLLLLLLZIL(moduleContext);
        C0Z12 c0z12 = (C0Z12) this.f.getValue();
        if (c0z12 != null) {
            c0z12.LJLLILLLL(moduleContext.LIZIZ, new AObjectS80S0200000_24(moduleContext, this, 8));
        }
        C0Z4H c0z4h = (C0Z4H) this.g.getValue();
        if (c0z4h != null) {
            c0z4h.LJJJJJ(moduleContext.LIZIZ, new AObjectS159S0100000_21(this, 150));
        }
    }

    @Subscribe
    public final void onOpenCommentInputPanelEvent(C528901v2 event) {
        View view;
        Integer numValueOf;
        Fragment fragment;
        Intrinsics.checkNotNullParameter(event, "event");
        if (event.LIZJ != null) {
            C0ZHL c0zhlB0 = B0();
            if (c0zhlB0 != null && (fragment = c0zhlB0.LIZIZ) != null) {
                numValueOf = Integer.valueOf(fragment.hashCode());
            } else {
                numValueOf = null;
            }
            if (!Intrinsics.areEqual(numValueOf, event.LIZJ)) {
                return;
            }
        }
        InterfaceC1071160ds7 interfaceC1071160ds7 = this.i;
        if (interfaceC1071160ds7 != null && (view = interfaceC1071160ds7.getView()) != null) {
            O0(view, event.LIZ, event.LIZIZ);
        }
    }

    @Subscribe
    public final void onCommentEvent(C1051100dLl event) {
        String string;
        C0ZHL c0zhlB0;
        Object next;
        C898510Z6o c898510Z6oH;
        FlatFeedModelToListHelper flatFeedModelToListHelperLJIIIIZZ;
        Intrinsics.checkNotNullParameter(event, "event");
        Object obj = null;
        if (event.LIZ == 4) {
            Object obj2 = event.LIZIZ;
            Intrinsics.checkNotNull(obj2, "null cannot be cast to non-null type kotlin.Array<*>");
            Object obj3 = ((Object[]) obj2)[1];
            if (obj3 == null || (string = obj3.toString()) == null || (c0zhlB0 = B0()) == null) {
                return;
            }
            Iterator<T> it = c0zhlB0.LIZLLL.LIZIZ().iterator();
            while (true) {
                if (it.hasNext()) {
                    next = it.next();
                    if (next instanceof InterfaceC887880Ylb) {
                        break;
                    }
                } else {
                    next = null;
                    break;
                }
            }
            if (next instanceof InterfaceC887880Ylb) {
                obj = next;
            }
            InterfaceC887880Ylb interfaceC887880Ylb = (InterfaceC887880Ylb) obj;
            if (interfaceC887880Ylb != null && (c898510Z6oH = interfaceC887880Ylb.h()) != null && (flatFeedModelToListHelperLJIIIIZZ = FlatFeedModelToListHelperKt.LJIIIIZZ(c898510Z6oH)) != null) {
                flatFeedModelToListHelperLJIIIIZZ.LIZLLL(new ALambdaS72S1000000_21(string, 0)).remove();
            }
        }
    }

    @Subscribe
    public final void onCommentFromPollingCardEvent(C1071150ds6 event) {
        InterfaceC887880Ylb interfaceC887880Ylb;
        C874120YAt c874120YAt;
        Object next;
        Intrinsics.checkNotNullParameter(event, "event");
        C0ZHL c0zhlB0 = B0();
        C898510Z6o c898510Z6oH = null;
        if (c0zhlB0 != null && (c874120YAt = c0zhlB0.LIZLLL) != null) {
            Iterator<T> it = c874120YAt.LIZIZ().iterator();
            while (true) {
                if (it.hasNext()) {
                    next = it.next();
                    if (next instanceof InterfaceC887880Ylb) {
                        break;
                    }
                } else {
                    next = null;
                    break;
                }
            }
            if (!(next instanceof InterfaceC887880Ylb)) {
                next = null;
            }
            interfaceC887880Ylb = (InterfaceC887880Ylb) next;
        } else {
            interfaceC887880Ylb = null;
        }
        Comment comment = event.LIZ;
        if (comment == null) {
            return;
        }
        if (interfaceC887880Ylb != null) {
            c898510Z6oH = interfaceC887880Ylb.h();
        }
        int iI0 = I0(c898510Z6oH, comment, this.j);
        if (iI0 >= 0) {
            Q0(iI0);
            P0();
        }
    }

    public void R0(FeedModel feedModel) {
        C896350YzG c896350YzGLIZ;
        LinearLayout linearLayout;
        Context context;
        View view;
        InterfaceC1071160ds7 commentBottomBarComponent;
        InterfaceC1071160ds7 interfaceC1071160ds7 = null;
        if (feedModel != null && (c896350YzGLIZ = C896360YzH.LIZ(feedModel)) != null && !c896350YzGLIZ.LIZLLL()) {
            this.j = c896350YzGLIZ;
            if (this.i == null || (N0() ^ (this.i instanceof InterestIntentionBottomBarComponent))) {
                C0ZHW c0zhw = (C0ZHW) this.h.getValue();
                if (c0zhw != null) {
                    linearLayout = c0zhw.f;
                } else {
                    linearLayout = null;
                }
                if (linearLayout == null) {
                    C1181120gjT.LIZJ("AbstractCBBM", "parent view not found", null);
                } else {
                    C0ZHL c0zhlB0 = B0();
                    if (c0zhlB0 != null && (context = c0zhlB0.LIZ) != null) {
                        InterfaceC1071160ds7 interfaceC1071160ds72 = this.i;
                        if (interfaceC1071160ds72 != null) {
                            view = interfaceC1071160ds72.getView();
                        } else {
                            view = null;
                        }
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(linearLayout, view);
                        if (N0()) {
                            commentBottomBarComponent = new InterestIntentionBottomBarComponent(context, linearLayout);
                        } else {
                            commentBottomBarComponent = new CommentBottomBarComponent(context, linearLayout);
                        }
                        View view2 = commentBottomBarComponent.getView();
                        if (view2 == null) {
                            C1181120gjT.LIZJ("AbstractCBBM", "Fail to create view", null);
                        } else {
                            linearLayout.addView(view2, new LinearLayout.LayoutParams(-1, -2));
                            commentBottomBarComponent.LIZ(this.d);
                            commentBottomBarComponent.LIZJ(K0());
                            interfaceC1071160ds7 = commentBottomBarComponent;
                        }
                    } else {
                        C1181120gjT.LIZJ("AbstractCBBM", "context should not be null", null);
                    }
                }
                this.i = interfaceC1071160ds7;
            }
            InterfaceC1071160ds7 interfaceC1071160ds73 = this.i;
            if (interfaceC1071160ds73 != null) {
                interfaceC1071160ds73.LIZIZ(this.j);
                return;
            }
            return;
        }
        this.j = null;
        InterfaceC1071160ds7 interfaceC1071160ds74 = this.i;
        if (interfaceC1071160ds74 == null) {
            return;
        }
        interfaceC1071160ds74.LIZIZ(null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Subscribe
    public final void onOpenCommentPanelForTopicCommentCardEvent(C1032060cr3 event) {
        Object obj;
        boolean zBooleanValue;
        Object obj2;
        String str;
        Object obj3;
        String str2;
        HashMap map;
        HashMap map2;
        Object obj4;
        Object obj5;
        Object obj6;
        HashMap map3;
        Object obj7;
        Object obj8;
        Boolean bool;
        Integer numValueOf;
        Fragment fragment;
        Intrinsics.checkNotNullParameter(event, "event");
        if (event.LIZLLL != null) {
            C0ZHL c0zhlB0 = B0();
            if (c0zhlB0 != null && (fragment = c0zhlB0.LIZIZ) != null) {
                numValueOf = Integer.valueOf(fragment.hashCode());
            } else {
                numValueOf = null;
            }
            if (!Intrinsics.areEqual(numValueOf, event.LIZLLL)) {
                return;
            }
        }
        WeakHashMap<Fragment, Observer<AwemeCommentCount>> weakHashMap = CommentJumpUtils.LIZ;
        C0ZHL c0zhlB02 = B0();
        Comment comment = event.LIZ;
        Map<String, Object> map4 = event.LIZIZ;
        Map<String, Object> map5 = event.LIZJ;
        if (c0zhlB02 != null && comment != null) {
            if (map4 != null) {
                String str3 = CaseFormat.LOWER_UNDERSCORE.to(CaseFormat.LOWER_CAMEL, "need_forced_show_keyboard_to_reply");
                Intrinsics.checkNotNullExpressionValue(str3, "to(...)");
                obj = map4.get(str3);
            } else {
                obj = null;
            }
            if ((obj instanceof Boolean) && (bool = (Boolean) obj) != null) {
                zBooleanValue = bool.booleanValue();
            } else {
                zBooleanValue = false;
            }
            if (map5 != null) {
                String str4 = CaseFormat.LOWER_UNDERSCORE.to(CaseFormat.LOWER_CAMEL, "enter_from");
                Intrinsics.checkNotNullExpressionValue(str4, "to(...)");
                obj2 = map5.get(str4);
            } else {
                obj2 = null;
            }
            if (obj2 instanceof String) {
                str = (String) obj2;
            } else {
                str = null;
            }
            String str5 = "";
            if (str == null) {
                str = "";
            }
            if (map5 != null) {
                String str6 = CaseFormat.LOWER_UNDERSCORE.to(CaseFormat.LOWER_CAMEL, "enter_method");
                Intrinsics.checkNotNullExpressionValue(str6, "to(...)");
                obj3 = map5.get(str6);
            } else {
                obj3 = null;
            }
            if (!(obj3 instanceof String) || (str2 = (String) obj3) == null) {
                str2 = "";
            }
            if ((map5 instanceof HashMap) && (map = (HashMap) map5) != null) {
                Object orDefault = map.getOrDefault("search_params", new HashMap());
                if (orDefault instanceof HashMap) {
                    map2 = (HashMap) orDefault;
                } else {
                    map2 = null;
                }
                if (map2 != null) {
                    Object obj9 = map.get("group_id");
                    if (obj9 == null) {
                        obj9 = "";
                    }
                    map2.putIfAbsent("ac_sentence_id", obj9);
                }
                if (map2 != null) {
                    Object obj10 = map.get("search_keyword");
                    if (obj10 == null) {
                        obj10 = "";
                    }
                    map2.putIfAbsent("trending_topic", obj10);
                }
                map.putIfAbsent("comment_category", "reply");
                if (map2 == null || (obj4 = map2.get("search_keyword")) == null) {
                    obj4 = "";
                }
                map.putIfAbsent(MiPushMessage.KEY_TOPIC, obj4);
                if (map2 == null || (obj5 = map2.get("search_id")) == null) {
                    obj5 = "";
                }
                map.putIfAbsent("impr_id", obj5);
                C882420Ycn c882420Ycn = C1972707hK.LIZ;
                if (map2 != null) {
                    obj6 = map2.get("search_id");
                } else {
                    obj6 = null;
                }
                map.putIfAbsent("log_pb", c882420Ycn.LIZIZ(String.valueOf(obj6)));
                Object orDefault2 = map.getOrDefault("hotspot_params", new HashMap());
                if (orDefault2 instanceof HashMap) {
                    map3 = (HashMap) orDefault2;
                    if (map3 != null) {
                        if (map2 == null || (obj7 = map2.get("ac_sentence_id")) == null) {
                            obj7 = "";
                        }
                        map3.putIfAbsent("ac_sentence_id", obj7);
                        if (map2 != null && (obj8 = map2.get("trending_topic")) != 0) {
                            str5 = obj8;
                        }
                        map3.putIfAbsent("trending_topic", str5);
                    }
                } else {
                    map3 = null;
                }
                map.put("hotspot_params", FormatExtensionKtKt.toJSONString(map3));
                map.put("search_params", FormatExtensionKtKt.toJSONString(map2));
            } else {
                map = new HashMap();
            }
            VideoCommentPageParam videoCommentPageParamLIZJ = CommentJumpUtils.LIZJ(null, c0zhlB02, comment, zBooleanValue, str2, str, map, null);
            if (videoCommentPageParamLIZJ != null) {
                if (videoCommentPageParamLIZJ.isForceOpenReply()) {
                    videoCommentPageParamLIZJ.setForceOpenBottomComment(true);
                }
                CommentJumpUtils.LJFF(null, c0zhlB02, videoCommentPageParamLIZJ, comment);
            }
        }
    }

    public static void J0(Object obj, String str, Map map) {
        if (obj != null) {
            if (!obj.getClass().isPrimitive() && !(obj instanceof String)) {
                ((HashMap) map).put(str, FormatExtensionKtKt.toJSONString(obj));
            } else {
                ((HashMap) map).put(str, obj.toString());
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:98:0x017d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void O0(final android.view.View r22, java.lang.String r23, java.util.Map<java.lang.String, java.lang.String> r24) {
        /*
            Method dump skipped, instructions count: 1000
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.discover.discuss.module.AbstractCommentBottomBarModule.O0(android.view.View, java.lang.String, java.util.Map):void");
    }
}
