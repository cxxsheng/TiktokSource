package com.bytedance.android.shopping.anchorv4.components;

import X.C337620D5h;
import X.C357840Dtj;
import X.C396401Zf;
import android.content.Context;
import android.net.Uri;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.core.app.ComponentActivity;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.Lifecycle;
import com.bytedance.android.ec.core.hybrid.utils.ECLiveHybridUtil;
import com.bytedance.android.ec.core.utils.ScreenUtils;
import com.bytedance.android.ec.host.api.hybrid.IECLiveHybridComponent;
import com.bytedance.android.shopping.anchorv4.data.AnchorV4DataManager;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import org.json.JSONObject;

/* loaded from: classes53.dex */
public final class PendantsComponent$scrollWatch$1 extends Lambda implements Function2<Integer, Integer, Unit> {
    public final /* synthetic */ PendantsComponent this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PendantsComponent$scrollWatch$1(PendantsComponent pendantsComponent) {
        super(2);
        this.this$0 = pendantsComponent;
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Unit invoke(Integer num, Integer num2) {
        Context context;
        PendantsComponent pendantsComponent;
        Map<String, PendantsComponentVO> map;
        PendantsComponentVO pendantsComponentVO;
        Timing timing;
        View view;
        Map<String, Object> mapLIZIZ;
        Context context2;
        Lifecycle lifecycle;
        View hybridView;
        int iLIZIZ;
        int iLIZIZ2;
        Integer direction;
        int iLIZIZ3;
        int iLIZIZ4;
        int iLIZIZ5;
        int iLIZIZ6;
        int iLIZIZ7;
        int iLIZIZ8;
        int iLIZIZ9;
        int iLIZIZ10;
        int iLIZIZ11;
        int iLIZIZ12;
        int iLIZIZ13;
        int iLIZIZ14;
        int iLIZIZ15;
        int iLIZIZ16;
        int iLIZIZ17;
        int iLIZIZ18;
        Integer height;
        Integer width;
        ComponentActivity componentActivity;
        JSONObject jSONObjectLJIJI;
        float fFloatValue;
        Timing timing2;
        View view2;
        Timing timing3;
        Float moveDistance;
        int iIntValue = num.intValue();
        int iIntValue2 = num2.intValue();
        ViewGroup viewGroup = this.this$0.LIZ;
        if (viewGroup != null && (context = viewGroup.getContext()) != null && (map = (pendantsComponent = this.this$0).LIZJ) != null) {
            for (Map.Entry<String, PendantsComponentVO> entry : map.entrySet()) {
                String key = entry.getKey();
                PendantsComponentVO value = entry.getValue();
                if (iIntValue <= 0) {
                    float f = iIntValue2;
                    float fullScreenHeight = ScreenUtils.getFullScreenHeight(context);
                    if (value != null && (timing3 = value.getTiming()) != null && (moveDistance = timing3.getMoveDistance()) != null) {
                        fFloatValue = moveDistance.floatValue();
                    } else {
                        fFloatValue = 1.0f;
                    }
                    if (f < fullScreenHeight * fFloatValue) {
                        if (value != null && (timing2 = value.getTiming()) != null && Intrinsics.areEqual(timing2.getOnlyShowOnce(), Boolean.FALSE) && (view2 = (View) ((LinkedHashMap) pendantsComponent.LIZIZ).get(key)) != null) {
                            view2.setVisibility(8);
                        }
                    }
                }
                if (value != null) {
                    if (pendantsComponent.LIZIZ.containsKey(key)) {
                        Map<String, PendantsComponentVO> map2 = pendantsComponent.LIZJ;
                        if (map2 != null && (pendantsComponentVO = map2.get(key)) != null && (timing = pendantsComponentVO.getTiming()) != null && Intrinsics.areEqual(timing.getOnlyShowOnce(), Boolean.FALSE) && (view = (View) ((LinkedHashMap) pendantsComponent.LIZIZ).get(key)) != null) {
                            view.setVisibility(0);
                        }
                    } else {
                        String data = value.getData();
                        if (data != null && (jSONObjectLJIJI = C337620D5h.LJIJI(data)) != null) {
                            mapLIZIZ = C396401Zf.LIZIZ(jSONObjectLJIJI);
                        } else {
                            mapLIZIZ = null;
                        }
                        Uri.Builder builderBuildUpon = Uri.parse(value.getSchema()).buildUpon();
                        if (mapLIZIZ != null) {
                            for (Map.Entry<String, Object> entry2 : mapLIZIZ.entrySet()) {
                                builderBuildUpon.appendQueryParameter(entry2.getKey(), entry2.getValue().toString());
                            }
                        }
                        AnchorV4DataManager.LIZ.getClass();
                        String str = AnchorV4DataManager.LJ;
                        if (str != null) {
                            builderBuildUpon.appendQueryParameter("identifier", str);
                        }
                        String string = builderBuildUpon.build().toString();
                        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
                        ViewGroup viewGroup2 = pendantsComponent.LIZ;
                        if (viewGroup2 != null && (context2 = viewGroup2.getContext()) != null) {
                            ECLiveHybridUtil.HybridType hybridType = ECLiveHybridUtil.HybridType.LYNX;
                            if ((context2 instanceof FragmentActivity) && (componentActivity = (ComponentActivity) context2) != null) {
                                lifecycle = componentActivity.getLifecycle();
                            } else {
                                lifecycle = null;
                            }
                            IECLiveHybridComponent iECLiveHybridComponentCreateLiveHybridComponent = ECLiveHybridUtil.createLiveHybridComponent(context2, string, null, null, null, hybridType, lifecycle, true, false, null, null);
                            if (iECLiveHybridComponentCreateLiveHybridComponent != null && (hybridView = iECLiveHybridComponentCreateLiveHybridComponent.getHybridView()) != null) {
                                ViewGroup viewGroup3 = pendantsComponent.LIZ;
                                Frame frame = value.getFrame();
                                if (frame != null && (width = frame.getWidth()) != null) {
                                    iLIZIZ = C357840Dtj.LIZIZ(width);
                                } else {
                                    iLIZIZ = 0;
                                }
                                Frame frame2 = value.getFrame();
                                if (frame2 != null && (height = frame2.getHeight()) != null) {
                                    iLIZIZ2 = C357840Dtj.LIZIZ(height);
                                } else {
                                    iLIZIZ2 = 0;
                                }
                                FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(iLIZIZ, iLIZIZ2);
                                Frame frame3 = value.getFrame();
                                if (frame3 != null && (direction = frame3.getDirection()) != null) {
                                    if (direction.intValue() == 0) {
                                        Integer alignType = value.getFrame().getAlignType();
                                        if (alignType != null) {
                                            if (alignType.intValue() == 0) {
                                                layoutParams.gravity = 19;
                                                Integer horizontalOffset = value.getFrame().getHorizontalOffset();
                                                if (horizontalOffset != null) {
                                                    iLIZIZ18 = C357840Dtj.LIZIZ(horizontalOffset);
                                                } else {
                                                    iLIZIZ18 = 0;
                                                }
                                                layoutParams.topMargin = iLIZIZ18;
                                            } else if (alignType.intValue() == 1) {
                                                layoutParams.gravity = 51;
                                                Integer horizontalOffset2 = value.getFrame().getHorizontalOffset();
                                                if (horizontalOffset2 != null) {
                                                    iLIZIZ17 = C357840Dtj.LIZIZ(horizontalOffset2);
                                                } else {
                                                    iLIZIZ17 = 0;
                                                }
                                                layoutParams.topMargin = iLIZIZ17;
                                            } else if (alignType.intValue() == 2) {
                                                layoutParams.gravity = 83;
                                                Integer horizontalOffset3 = value.getFrame().getHorizontalOffset();
                                                if (horizontalOffset3 != null) {
                                                    iLIZIZ16 = C357840Dtj.LIZIZ(horizontalOffset3);
                                                } else {
                                                    iLIZIZ16 = 0;
                                                }
                                                layoutParams.bottomMargin = -iLIZIZ16;
                                            }
                                        }
                                        Integer verticalOffset = value.getFrame().getVerticalOffset();
                                        if (verticalOffset != null) {
                                            iLIZIZ15 = C357840Dtj.LIZIZ(verticalOffset);
                                        } else {
                                            iLIZIZ15 = 0;
                                        }
                                        layoutParams.leftMargin = iLIZIZ15;
                                    } else if (direction != null) {
                                        if (direction.intValue() == 2) {
                                            Integer alignType2 = value.getFrame().getAlignType();
                                            if (alignType2 != null) {
                                                if (alignType2.intValue() == 0) {
                                                    layoutParams.gravity = 21;
                                                    Integer horizontalOffset4 = value.getFrame().getHorizontalOffset();
                                                    if (horizontalOffset4 != null) {
                                                        iLIZIZ14 = C357840Dtj.LIZIZ(horizontalOffset4);
                                                    } else {
                                                        iLIZIZ14 = 0;
                                                    }
                                                    layoutParams.topMargin = iLIZIZ14;
                                                } else if (alignType2.intValue() == 1) {
                                                    layoutParams.gravity = 53;
                                                    Integer horizontalOffset5 = value.getFrame().getHorizontalOffset();
                                                    if (horizontalOffset5 != null) {
                                                        iLIZIZ13 = C357840Dtj.LIZIZ(horizontalOffset5);
                                                    } else {
                                                        iLIZIZ13 = 0;
                                                    }
                                                    layoutParams.topMargin = iLIZIZ13;
                                                } else if (alignType2.intValue() == 2) {
                                                    layoutParams.gravity = 85;
                                                    Integer horizontalOffset6 = value.getFrame().getHorizontalOffset();
                                                    if (horizontalOffset6 != null) {
                                                        iLIZIZ12 = C357840Dtj.LIZIZ(horizontalOffset6);
                                                    } else {
                                                        iLIZIZ12 = 0;
                                                    }
                                                    layoutParams.bottomMargin = -iLIZIZ12;
                                                }
                                            }
                                            Integer verticalOffset2 = value.getFrame().getVerticalOffset();
                                            if (verticalOffset2 != null) {
                                                iLIZIZ11 = C357840Dtj.LIZIZ(verticalOffset2);
                                            } else {
                                                iLIZIZ11 = 0;
                                            }
                                            layoutParams.rightMargin = -iLIZIZ11;
                                        } else if (direction.intValue() == 1) {
                                            Integer alignType3 = value.getFrame().getAlignType();
                                            if (alignType3 != null) {
                                                if (alignType3.intValue() == 0) {
                                                    layoutParams.gravity = 49;
                                                    Integer horizontalOffset7 = value.getFrame().getHorizontalOffset();
                                                    if (horizontalOffset7 != null) {
                                                        iLIZIZ10 = C357840Dtj.LIZIZ(horizontalOffset7);
                                                    } else {
                                                        iLIZIZ10 = 0;
                                                    }
                                                    layoutParams.leftMargin = iLIZIZ10;
                                                } else if (alignType3.intValue() == 1) {
                                                    layoutParams.gravity = 51;
                                                    Integer horizontalOffset8 = value.getFrame().getHorizontalOffset();
                                                    if (horizontalOffset8 != null) {
                                                        iLIZIZ9 = C357840Dtj.LIZIZ(horizontalOffset8);
                                                    } else {
                                                        iLIZIZ9 = 0;
                                                    }
                                                    layoutParams.leftMargin = iLIZIZ9;
                                                } else if (alignType3.intValue() == 2) {
                                                    layoutParams.gravity = 53;
                                                    Integer horizontalOffset9 = value.getFrame().getHorizontalOffset();
                                                    if (horizontalOffset9 != null) {
                                                        iLIZIZ8 = C357840Dtj.LIZIZ(horizontalOffset9);
                                                    } else {
                                                        iLIZIZ8 = 0;
                                                    }
                                                    layoutParams.rightMargin = -iLIZIZ8;
                                                }
                                            }
                                            Integer verticalOffset3 = value.getFrame().getVerticalOffset();
                                            if (verticalOffset3 != null) {
                                                iLIZIZ7 = C357840Dtj.LIZIZ(verticalOffset3);
                                            } else {
                                                iLIZIZ7 = 0;
                                            }
                                            layoutParams.topMargin = iLIZIZ7;
                                        } else if (direction.intValue() == 3) {
                                            Integer alignType4 = value.getFrame().getAlignType();
                                            if (alignType4 != null) {
                                                if (alignType4.intValue() == 0) {
                                                    layoutParams.gravity = 81;
                                                    Integer horizontalOffset10 = value.getFrame().getHorizontalOffset();
                                                    if (horizontalOffset10 != null) {
                                                        iLIZIZ6 = C357840Dtj.LIZIZ(horizontalOffset10);
                                                    } else {
                                                        iLIZIZ6 = 0;
                                                    }
                                                    layoutParams.leftMargin = iLIZIZ6;
                                                } else if (alignType4.intValue() == 1) {
                                                    layoutParams.gravity = 83;
                                                    Integer horizontalOffset11 = value.getFrame().getHorizontalOffset();
                                                    if (horizontalOffset11 != null) {
                                                        iLIZIZ5 = C357840Dtj.LIZIZ(horizontalOffset11);
                                                    } else {
                                                        iLIZIZ5 = 0;
                                                    }
                                                    layoutParams.leftMargin = iLIZIZ5;
                                                } else if (alignType4.intValue() == 2) {
                                                    layoutParams.gravity = 85;
                                                    Integer horizontalOffset12 = value.getFrame().getHorizontalOffset();
                                                    if (horizontalOffset12 != null) {
                                                        iLIZIZ4 = C357840Dtj.LIZIZ(horizontalOffset12);
                                                    } else {
                                                        iLIZIZ4 = 0;
                                                    }
                                                    layoutParams.rightMargin = -iLIZIZ4;
                                                }
                                            }
                                            Integer verticalOffset4 = value.getFrame().getVerticalOffset();
                                            if (verticalOffset4 != null) {
                                                iLIZIZ3 = C357840Dtj.LIZIZ(verticalOffset4);
                                            } else {
                                                iLIZIZ3 = 0;
                                            }
                                            layoutParams.bottomMargin = -iLIZIZ3;
                                        }
                                    }
                                }
                                viewGroup3.addView(hybridView, layoutParams);
                                pendantsComponent.LIZIZ.put(key, hybridView);
                            }
                        }
                    }
                }
            }
        }
        return Unit.INSTANCE;
    }
}
