package com.ss.android.ugc.aweme.profile.model;

import X.C1327980kYL;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;
import com.ss.android.ugc.aweme.profile.util.RegionLevel;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes22.dex */
public class SelectedLocationViewModel extends ViewModel {
    public MutableLiveData<ArrayList<RegionLevel>> selectedLocation;
    public List<C1327980kYL> selectedLocationV3 = new ArrayList();

    public final List<C1327980kYL> Zk1() {
        return this.selectedLocationV3;
    }

    public final MutableLiveData<ArrayList<RegionLevel>> Yk1() {
        if (this.selectedLocation == null) {
            this.selectedLocation = new MutableLiveData<>();
            ArrayList<RegionLevel> arrayList = new ArrayList<>();
            int i = 0;
            do {
                arrayList.add(new RegionLevel());
                i++;
            } while (i < 5);
            this.selectedLocation.setValue(arrayList);
        }
        return this.selectedLocation;
    }

    public final void al1(List<C1327980kYL> list) {
        this.selectedLocationV3 = list;
    }
}
