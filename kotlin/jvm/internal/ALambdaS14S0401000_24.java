package kotlin.jvm.internal;

import X.C1052250dNc;
import X.C1053000dOp;
import X.InterfaceC1052400dNr;
import android.content.Context;
import android.content.res.Resources;
import android.view.View;
import androidx.lifecycle.MutableLiveData;
import com.bytedance.dux.toast.DuxToastV2;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.api.BaseResponse;
import com.ss.android.ugc.aweme.comment.model.CommentProtectionSettingItem;
import com.ss.android.ugc.aweme.feed.long_press_panel.modules.LongPressPanelMultiShareModule;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.im.extension.ViewExtensionKt;
import com.ss.android.ugc.aweme.im.service.utils.IMExtensionsKt;
import com.ss.android.ugc.aweme.share.viewmodel.SocialIMViewModel;
import com.ss.android.ugc.aweme.views.RoundedLinearLayout;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* loaded from: classes18.dex */
public class ALambdaS14S0401000_24 extends Lambda implements Function1 {
    public final int $t;
    public int i4;
    public Object l0;
    public Object l1;
    public Object l2;
    public Object l3;

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        switch (this.$t) {
            case 0:
                return invoke$0(this, obj);
            case 1:
                return invoke$1(this, obj);
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS14S0401000_24 aLambdaS14S0401000_24, Object obj) {
        String string;
        CommentProtectionSettingItem commentProtectionSettingItem;
        BaseResponse baseResponse = (BaseResponse) obj;
        String aid = null;
        if (baseResponse.status_code == 0) {
            DuxToastV2 duxToastV2 = DuxToastV2.INSTANCE;
            Context context = (Context) aLambdaS14S0401000_24.l1;
            DuxToastV2.makeShowSystemToast$default(duxToastV2, context, context.getString(R.string.__res_0x7f110a3a), null, null, 0, false, null, false, 252, null);
            ((Aweme) aLambdaS14S0401000_24.l0).commentProtectionMode = aLambdaS14S0401000_24.i4;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("CommentProtection => api request success: aid(");
            Aweme aweme = (Aweme) aLambdaS14S0401000_24.l0;
            if (aweme != null) {
                aid = aweme.getAid();
            }
            sb.append(aid);
            sb.append("), fromMode(");
            sb.append((Integer) aLambdaS14S0401000_24.l2);
            sb.append("), toMode(");
            sb.append(aLambdaS14S0401000_24.i4);
            sb.append(')');
            C1053000dOp.LJI(StringBuilderCache.release(sb));
            InterfaceC1052400dNr interfaceC1052400dNr = (InterfaceC1052400dNr) aLambdaS14S0401000_24.l3;
            CommentProtectionSettingItem[] commentProtectionSettingItemArr = C1052250dNc.LIZ;
            CommentProtectionSettingItem[] commentProtectionSettingItemArr2 = C1052250dNc.LIZIZ;
            int i = aLambdaS14S0401000_24.i4;
            int length = commentProtectionSettingItemArr2.length;
            int i2 = 0;
            while (true) {
                if (i2 < length) {
                    commentProtectionSettingItem = commentProtectionSettingItemArr2[i2];
                    if (commentProtectionSettingItem.LIZJ() == i) {
                        break;
                    }
                    i2++;
                } else {
                    CommentProtectionSettingItem[] commentProtectionSettingItemArr3 = C1052250dNc.LIZ;
                    commentProtectionSettingItem = C1052250dNc.LIZ[0];
                    break;
                }
            }
            interfaceC1052400dNr.LIZ(commentProtectionSettingItem);
        } else {
            if (IMExtensionsKt.isNonNullOrEmpty(baseResponse.status_msg)) {
                string = baseResponse.status_msg;
            } else {
                string = ((Context) aLambdaS14S0401000_24.l1).getString(R.string.__res_0x7f111cfd);
            }
            DuxToastV2.makeShowSystemToast$default(DuxToastV2.INSTANCE, (Context) aLambdaS14S0401000_24.l1, string, null, null, 0, false, null, false, 252, null);
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("CommentProtection => api request failed: aid(");
            Aweme aweme2 = (Aweme) aLambdaS14S0401000_24.l0;
            if (aweme2 != null) {
                aid = aweme2.getAid();
            }
            sb2.append(aid);
            sb2.append("), fromMode(");
            sb2.append((Integer) aLambdaS14S0401000_24.l2);
            sb2.append("), toMode(");
            sb2.append(aLambdaS14S0401000_24.i4);
            sb2.append("), ex(");
            sb2.append(baseResponse.status_code);
            sb2.append("):");
            sb2.append(string);
            C1053000dOp.LJFF(StringBuilderCache.release(sb2));
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS14S0401000_24 aLambdaS14S0401000_24, Object obj) throws Resources.NotFoundException {
        MutableLiveData<Boolean> mutableLiveData;
        List<View> listLIZ;
        View rootView;
        List<View> listLIZ2;
        if (!((Boolean) obj).booleanValue()) {
            View view = (View) aLambdaS14S0401000_24.l0;
            if (view != null) {
                view.setVisibility(8);
            }
            View view2 = (View) aLambdaS14S0401000_24.l1;
            if (view2 != null && (listLIZ2 = ViewExtensionKt.LIZ(view2)) != null) {
                for (View view3 : listLIZ2) {
                    if (view3 instanceof RoundedLinearLayout) {
                        view3.setAlpha(1.0f);
                    }
                }
            }
            LongPressPanelMultiShareModule longPressPanelMultiShareModule = (LongPressPanelMultiShareModule) aLambdaS14S0401000_24.l3;
            View rootView2 = ((View) aLambdaS14S0401000_24.l2).getRootView();
            if (rootView2 != null) {
                rootView = rootView2.getRootView();
            } else {
                rootView = null;
            }
            longPressPanelMultiShareModule.LJJJJI(rootView);
            ((LongPressPanelMultiShareModule) aLambdaS14S0401000_24.l3).LJJIL(aLambdaS14S0401000_24.i4, Integer.valueOf(R.color.__res_0x7f060167));
        } else {
            View view4 = (View) aLambdaS14S0401000_24.l0;
            if (view4 != null) {
                view4.setVisibility(0);
            }
            View view5 = (View) aLambdaS14S0401000_24.l1;
            if (view5 != null && (listLIZ = ViewExtensionKt.LIZ(view5)) != null) {
                for (View view6 : listLIZ) {
                    if (view6 instanceof RoundedLinearLayout) {
                        view6.setAlpha(0.2f);
                    }
                }
            }
            SocialIMViewModel socialIMViewModel = ((LongPressPanelMultiShareModule) aLambdaS14S0401000_24.l3).n;
            if (socialIMViewModel != null && (mutableLiveData = socialIMViewModel.f12338m) != null && Intrinsics.areEqual(mutableLiveData.getValue(), Boolean.FALSE)) {
                ((LongPressPanelMultiShareModule) aLambdaS14S0401000_24.l3).LJJIL(aLambdaS14S0401000_24.i4, Integer.valueOf(R.color.ConstTextInverse));
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS14S0401000_24(View view, View view2, LongPressPanelMultiShareModule longPressPanelMultiShareModule, View view3, int i, int i2) {
        super(1);
        this.$t = i2;
        this.l0 = view;
        this.l1 = view2;
        this.l3 = longPressPanelMultiShareModule;
        this.l2 = view3;
        this.i4 = i;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS14S0401000_24(Context context, Aweme aweme, int i, Integer num, InterfaceC1052400dNr interfaceC1052400dNr, int i2) {
        super(1);
        this.$t = i2;
        this.l1 = context;
        this.l0 = aweme;
        this.i4 = i;
        this.l2 = num;
        this.l3 = interfaceC1052400dNr;
    }
}
