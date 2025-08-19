package kotlin.jvm.internal;

import X.C1430760nE7;
import X.C18B0;
import X.C21209117sU;
import X.InterfaceC21118017dn;
import X.InterfaceC21118217dp;
import com.bytedance.android.live.core.utils.screen.FoldScreenUtils;
import com.bytedance.android.livesdk.announcement.AnnouncementApi;
import com.bytedance.android.livesdk.dispatch.instance.impl.SubscribeAnchorInstance;
import com.bytedance.android.livesdk.gift.grouplive.component.GroupComponentDataStore;
import com.bytedance.android.livesdk.gift.grouplive.component.GroupComponentState;
import com.bytedance.android.livesdk.gift.grouplive.component.model.ContainerPosition;
import com.bytedance.android.livesdk.gift.grouplive.component.model.Layout;
import com.bytedance.android.livesdk.padutils.PadConfigUtils;
import com.bytedance.android.livesdk.revenue.room.RevPadOrientation;
import com.bytedance.android.livesdk.rxbus.RxBus;
import com.bytedance.android.livesdk.schema.interfaces.IBaseCallbackSchemaHandler;
import com.bytedance.common.profilesdk.ProfileManager;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Ref;

/* loaded from: classes39.dex */
public class ALambdaS124S1200000_43 extends Lambda implements Function1 {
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
            default:
                return null;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS124S1200000_43 aLambdaS124S1200000_43, Object obj) {
        if (((AnnouncementApi.SubscribeRequestResponse) ((C1430760nE7) obj).data).getResponseStatus() == 1) {
            IBaseCallbackSchemaHandler.SchemaCallback schemaCallback = (IBaseCallbackSchemaHandler.SchemaCallback) aLambdaS124S1200000_43.l1;
            if (schemaCallback != null) {
                schemaCallback.onSuccess(0, "");
            }
            if (Intrinsics.areEqual(aLambdaS124S1200000_43.s0, ProfileManager.VERSION)) {
                ((SubscribeAnchorInstance) aLambdaS124S1200000_43.l2).getClass();
                RxBus.LIZJ().LIZ(new C18B0(true));
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS124S1200000_43 aLambdaS124S1200000_43, Object obj) {
        if (((AnnouncementApi.SubscribeRequestResponse) ((C1430760nE7) obj).data).getResponseStatus() == 1) {
            IBaseCallbackSchemaHandler.SchemaCallback schemaCallback = (IBaseCallbackSchemaHandler.SchemaCallback) aLambdaS124S1200000_43.l1;
            if (schemaCallback != null) {
                schemaCallback.onSuccess(0, "");
            }
            if (Intrinsics.areEqual(aLambdaS124S1200000_43.s0, ProfileManager.VERSION)) {
                ((SubscribeAnchorInstance) aLambdaS124S1200000_43.l2).getClass();
                RxBus.LIZJ().LIZ(new C18B0(false));
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS124S1200000_43 aLambdaS124S1200000_43, Object obj) {
        Layout layout;
        ContainerPosition containerPosition;
        String str;
        String str2;
        InterfaceC21118017dn mutateExternal = (InterfaceC21118017dn) obj;
        Intrinsics.checkNotNullParameter(mutateExternal, "$this$mutateExternal");
        String str3 = null;
        if (((Ref.ObjectRef) aLambdaS124S1200000_43.l1).element == GroupComponentState.Mode.EXPAND) {
            String str4 = aLambdaS124S1200000_43.s0;
            GroupComponentState.Style style = GroupComponentState.Style.VERTICAL;
            if (Intrinsics.areEqual(str4, style.getValue())) {
                InterfaceC21118217dp<GroupComponentDataStore, String> interfaceC21118217dpLJIJ = ((GroupComponentDataStore) aLambdaS124S1200000_43.l2).LJIJ();
                C21209117sU c21209117sU = (C21209117sU) mutateExternal.LIZIZ(((GroupComponentDataStore) aLambdaS124S1200000_43.l2).LJIILJJIL());
                if (c21209117sU != null) {
                    str2 = c21209117sU.LJ;
                } else {
                    str2 = null;
                }
                mutateExternal.LIZ(interfaceC21118217dpLJIJ, str2);
                mutateExternal.LIZ(((GroupComponentDataStore) aLambdaS124S1200000_43.l2).LJIIZILJ(), style);
            }
            String str5 = aLambdaS124S1200000_43.s0;
            GroupComponentState.Style style2 = GroupComponentState.Style.HORIZONTAL;
            if (Intrinsics.areEqual(str5, style2.getValue())) {
                InterfaceC21118217dp<GroupComponentDataStore, String> interfaceC21118217dpLJIJ2 = ((GroupComponentDataStore) aLambdaS124S1200000_43.l2).LJIJ();
                C21209117sU c21209117sU2 = (C21209117sU) mutateExternal.LIZIZ(((GroupComponentDataStore) aLambdaS124S1200000_43.l2).LJIILJJIL());
                if (c21209117sU2 != null) {
                    str = c21209117sU2.LJI;
                } else {
                    str = null;
                }
                mutateExternal.LIZ(interfaceC21118217dpLJIJ2, str);
                mutateExternal.LIZ(((GroupComponentDataStore) aLambdaS124S1200000_43.l2).LJIIZILJ(), style2);
            }
            String str6 = aLambdaS124S1200000_43.s0;
            GroupComponentState.Style style3 = GroupComponentState.Style.DEFAULT;
            if (Intrinsics.areEqual(str6, style3.getValue())) {
                InterfaceC21118217dp<GroupComponentDataStore, String> interfaceC21118217dpLJIJ3 = ((GroupComponentDataStore) aLambdaS124S1200000_43.l2).LJIJ();
                C21209117sU c21209117sU3 = (C21209117sU) mutateExternal.LIZIZ(((GroupComponentDataStore) aLambdaS124S1200000_43.l2).LJIILJJIL());
                if (c21209117sU3 != null) {
                    str3 = c21209117sU3.LJ;
                }
                mutateExternal.LIZ(interfaceC21118217dpLJIJ3, str3);
                mutateExternal.LIZ(((GroupComponentDataStore) aLambdaS124S1200000_43.l2).LJIIZILJ(), style3);
            }
            if ((!PadConfigUtils.LIZJ() || ((GroupComponentDataStore) aLambdaS124S1200000_43.l2).g.k5() != RevPadOrientation.LANDSCAPE) && !FoldScreenUtils.LJFF()) {
                InterfaceC21118217dp<GroupComponentDataStore, Layout> interfaceC21118217dpLJIILLIIL = ((GroupComponentDataStore) aLambdaS124S1200000_43.l2).LJIILLIIL();
                C21209117sU c21209117sU4 = (C21209117sU) mutateExternal.LIZIZ(((GroupComponentDataStore) aLambdaS124S1200000_43.l2).LJIILJJIL());
                if (c21209117sU4 == null || (containerPosition = c21209117sU4.LIZLLL) == null || (layout = containerPosition.getLayout()) == null) {
                    layout = new Layout(0.0f, 1.0f, 0.0f, 0.0f, 1.0f, 1.0f);
                }
                mutateExternal.LIZ(interfaceC21118217dpLJIILLIIL, layout);
            } else {
                mutateExternal.LIZ(((GroupComponentDataStore) aLambdaS124S1200000_43.l2).LJIILLIIL(), new Layout(0.0f, 1.0f, 0.0f, 0.0f, 1.0f, 1.0f));
            }
        } else {
            InterfaceC21118217dp<GroupComponentDataStore, String> interfaceC21118217dpLJIJ4 = ((GroupComponentDataStore) aLambdaS124S1200000_43.l2).LJIJ();
            C21209117sU c21209117sU5 = (C21209117sU) mutateExternal.LIZIZ(((GroupComponentDataStore) aLambdaS124S1200000_43.l2).LJIILJJIL());
            if (c21209117sU5 != null) {
                str3 = c21209117sU5.LJFF;
            }
            mutateExternal.LIZ(interfaceC21118217dpLJIJ4, str3);
            mutateExternal.LIZ(((GroupComponentDataStore) aLambdaS124S1200000_43.l2).LJIILLIIL(), new Layout(0.0f, 1.0f, 0.0f, 0.0f, 1.0f, 1.0f));
        }
        mutateExternal.LIZ(((GroupComponentDataStore) aLambdaS124S1200000_43.l2).LJIILL(), ((Ref.ObjectRef) aLambdaS124S1200000_43.l1).element);
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS124S1200000_43(IBaseCallbackSchemaHandler.SchemaCallback schemaCallback, IBaseCallbackSchemaHandler.SchemaCallback<String> schemaCallback2, String str, SubscribeAnchorInstance subscribeAnchorInstance) {
        super(1);
        this.$t = subscribeAnchorInstance;
        this.l1 = schemaCallback;
        this.s0 = schemaCallback2;
        this.l2 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS124S1200000_43(Ref.ObjectRef objectRef, Ref.ObjectRef<GroupComponentState.Mode> objectRef2, String str, GroupComponentDataStore groupComponentDataStore) {
        super(1);
        this.$t = groupComponentDataStore;
        this.l1 = objectRef;
        this.s0 = objectRef2;
        this.l2 = str;
    }
}
