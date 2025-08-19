package com.ss.android.ugc.aweme.im.sdk.relations.newpanel.feedmore.head;

import X.C0MQN;
import X.C0MQP;
import X.C1740710vI2;
import X.C1840600xt9;
import X.C1842120xvb;
import X.C572370MQe;
import X.InterfaceC572350MQc;
import android.content.Context;
import android.graphics.Rect;
import android.view.MotionEvent;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.commerce.base.res.ResUtilKt;
import com.bytedance.dux.text.DuxTextView;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.im.picker.params.provided.render.DefaultHeadRender;
import com.ss.android.ugc.aweme.im.sdk.abtest.ABTestSelectPanelUIRefactor;
import com.ss.android.ugc.aweme.im.sdk.relations.newpanel.feedmore.head.ShareFeedMoreHeadRender;
import com.ss.android.ugc.aweme.im.service.experiment.ImSharePanelTextConfigExp;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Unit;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes6.dex */
public final class ShareFeedMoreHeadRender extends DefaultHeadRender {
    public final C572370MQe LJ;

    public static final class Companion {

        /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
        /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
        public static final class ShareHeadEnum {
            public static final /* synthetic */ EnumEntries $ENTRIES;
            public static final /* synthetic */ ShareHeadEnum[] $VALUES;
            public static final ShareHeadEnum FOLLOW;
            public static final ShareHeadEnum RECENT;
            public final String headId;

            public static EnumEntries<ShareHeadEnum> getEntries() {
                return $ENTRIES;
            }

            public final String getHeadId() {
                return this.headId;
            }

            public static ShareHeadEnum[] values() {
                return (ShareHeadEnum[]) $VALUES.clone();
            }

            static {
                ShareHeadEnum shareHeadEnum = new ShareHeadEnum("RECENT", 0, "最近聊天");
                RECENT = shareHeadEnum;
                ShareHeadEnum shareHeadEnum2 = new ShareHeadEnum("FOLLOW", 1, "我的关注");
                FOLLOW = shareHeadEnum2;
                ShareHeadEnum[] shareHeadEnumArr = {shareHeadEnum, shareHeadEnum2};
                $VALUES = shareHeadEnumArr;
                $ENTRIES = EnumEntriesKt.enumEntries(shareHeadEnumArr);
            }

            public static ShareHeadEnum valueOf(String str) {
                return (ShareHeadEnum) Enum.valueOf(ShareHeadEnum.class, str);
            }

            public ShareHeadEnum(String str, int i, String str2) {
                this.headId = str2;
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.im.picker.params.provided.render.DefaultHeadRender, X.C0MQR
    public final boolean LIZLLL() {
        return false;
    }

    @Override // com.ss.android.ugc.aweme.im.picker.params.provided.render.DefaultHeadRender, X.C0MQR
    public final InterfaceC572350MQc LIZIZ() {
        return this.LJ;
    }

    @Override // com.ss.android.ugc.aweme.im.picker.params.provided.render.DefaultHeadRender, X.C0MQR
    public final Map<String, C0MQN> LJ(List<C1842120xvb> modelList) {
        String string;
        Intrinsics.checkNotNullParameter(modelList, "modelList");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        Companion.ShareHeadEnum shareHeadEnum = Companion.ShareHeadEnum.RECENT;
        String headId = shareHeadEnum.getHeadId();
        String headId2 = shareHeadEnum.getHeadId();
        if (ABTestSelectPanelUIRefactor.LIZ()) {
            string = C1740710vI2.LIZJ().getString(R.string.__res_0x7f114739);
        } else {
            string = "";
        }
        linkedHashMap.put(headId, new C0MQN(headId2, string, (C0MQP) null, 12));
        Companion.ShareHeadEnum shareHeadEnum2 = Companion.ShareHeadEnum.FOLLOW;
        String headId3 = shareHeadEnum2.getHeadId();
        String headId4 = shareHeadEnum2.getHeadId();
        String string2 = C1740710vI2.LIZJ().getString(R.string.__res_0x7f113b29);
        Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
        linkedHashMap.put(headId3, new C0MQN(headId4, ImSharePanelTextConfigExp.LIZIZ(string2, ImSharePanelTextConfigExp.LIZ().LJII()), (C0MQP) null, 12));
        return linkedHashMap;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v2, types: [X.0MQe] */
    public ShareFeedMoreHeadRender(final String str, final C1840600xt9 c1840600xt9, final Function1<? super View, Unit> function1) {
        C572370MQe c572370MQe;
        if (c1840600xt9 != null) {
            c572370MQe = new InterfaceC572350MQc(str, c1840600xt9, function1) { // from class: X.0MQe
                public final String LIZ;
                public final C1840600xt9 LIZIZ;
                public final Function1<View, Unit> LIZJ;
                public DuxTextView LIZLLL;
                public ImageView LJ;

                public final void LIZJ(String actionType) {
                    Intrinsics.checkNotNullParameter(actionType, "actionType");
                    C1849320y7D c1849320y7D = (C1849320y7D) C1866710yZG.LIZLLL();
                    c1849320y7D.LJJIFFI("action_type", actionType);
                    c1849320y7D.LJJIFFI("enter_method", this.LIZ);
                    C561100Lsn.LIZ(c1849320y7D, "share_to_group_entrance_action");
                }

                @Override // X.InterfaceC572350MQc
                public final View LIZ(Context context, C0MQN state) {
                    Intrinsics.checkNotNullParameter(context, "context");
                    Intrinsics.checkNotNullParameter(state, "state");
                    View viewInflate = View.inflate(context, R.layout.__res_0x7f0d1c2b, null);
                    this.LIZLLL = (DuxTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.fj__res_0x7f0a284f);
                    this.LJ = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.fiq);
                    View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.title);
                    Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
                    ((TextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById).setText(state.LIZIZ);
                    if (Intrinsics.areEqual(state.LIZ, ShareFeedMoreHeadRender.Companion.ShareHeadEnum.RECENT.getHeadId())) {
                        DuxTextView duxTextView = this.LIZLLL;
                        if (duxTextView != null) {
                            duxTextView.setVisibility(0);
                        }
                        ImageView imageView = this.LJ;
                        if (imageView != null) {
                            imageView.setVisibility(0);
                        }
                        DuxTextView duxTextView2 = this.LIZLLL;
                        if (duxTextView2 != null) {
                            duxTextView2.setText(this.LIZIZ.LIZIZ);
                        }
                        DuxTextView duxTextView3 = this.LIZLLL;
                        if (duxTextView3 != null) {
                            duxTextView3.setTextColor(ResUtilKt.getColor(R.color.__res_0x7f0611af));
                        }
                        Integer num = this.LIZIZ.LIZJ;
                        if (num != null) {
                            int iIntValue = num.intValue();
                            ImageView imageView2 = this.LJ;
                            if (imageView2 != null) {
                                imageView2.setBackground(ResUtilKt.getDrawable(iIntValue));
                            }
                        }
                        LIZJ("show");
                    } else {
                        DuxTextView duxTextView4 = this.LIZLLL;
                        if (duxTextView4 != null) {
                            duxTextView4.setVisibility(8);
                        }
                        ImageView imageView3 = this.LJ;
                        if (imageView3 != null) {
                            imageView3.setVisibility(8);
                            return viewInflate;
                        }
                    }
                    return viewInflate;
                }

                /* JADX WARN: Multi-variable type inference failed */
                {
                    Intrinsics.checkNotNullParameter(c1840600xt9, "headClickInfo");
                    this.LIZ = str;
                    this.LIZIZ = c1840600xt9;
                    this.LIZJ = function1;
                }

                @Override // X.InterfaceC572350MQc
                public final void LIZIZ(C0MQN headInfo, MotionEvent event, Rect headerRect) {
                    Intrinsics.checkNotNullParameter(headInfo, "headInfo");
                    Intrinsics.checkNotNullParameter(event, "event");
                    Intrinsics.checkNotNullParameter(headerRect, "headerRect");
                    DuxTextView duxTextView = this.LIZLLL;
                    if (duxTextView != null && duxTextView.getVisibility() == 0) {
                        float x = event.getX() - headerRect.left;
                        float y = event.getY() - headerRect.top;
                        if (x >= duxTextView.getLeft() && x <= duxTextView.getRight() && x >= duxTextView.getTop() && y <= duxTextView.getBottom()) {
                            Function1<View, Unit> function12 = this.LIZJ;
                            if (function12 != null) {
                                function12.invoke(this.LIZLLL);
                            }
                            LIZJ("click");
                        }
                    }
                }
            };
        } else {
            c572370MQe = null;
        }
        this.LJ = c572370MQe;
    }
}
