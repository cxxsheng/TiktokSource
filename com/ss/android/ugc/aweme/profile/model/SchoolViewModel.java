package com.ss.android.ugc.aweme.profile.model;

import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;

/* loaded from: classes33.dex */
public class SchoolViewModel extends ViewModel {
    public MutableLiveData<String> schoolName = new MutableLiveData<>();
    public MutableLiveData<String> collegeName = new MutableLiveData<>();
    public MutableLiveData<String> enrollYear = new MutableLiveData<>();
    public MutableLiveData<Integer> degree = new MutableLiveData<>();
    public MutableLiveData<Integer> showRange = new MutableLiveData<>();

    public final MutableLiveData Yk1() {
        return this.collegeName;
    }

    public final MutableLiveData<Integer> Zk1() {
        return this.degree;
    }

    public final MutableLiveData al1() {
        return this.enrollYear;
    }

    public final MutableLiveData bl1() {
        return this.schoolName;
    }

    public final MutableLiveData<Integer> cl1() {
        return this.showRange;
    }

    public SchoolViewModel() {
        this.schoolName.setValue("");
        this.collegeName.setValue("");
        this.enrollYear.setValue("");
        this.degree.setValue(0);
        this.showRange.setValue(1);
    }

    public final void dl1(String str) {
        this.collegeName.setValue(str);
    }

    public final void fl1(String str) {
        this.enrollYear.setValue(str);
    }

    public final void gl1(String str) {
        this.schoolName.setValue(str);
    }

    public final void el1(int i) {
        this.degree.setValue(Integer.valueOf(i));
    }

    public final void hl1(int i) {
        this.showRange.setValue(Integer.valueOf(i));
    }
}
